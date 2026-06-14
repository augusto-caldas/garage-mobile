package sdh3.project1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;

import java.util.List;

public class MyRecyclerviewAdapter extends RecyclerView.Adapter<MyRecyclerviewAdapter.MyViewHolder> {

    List<vehicle> vehiclesList;
    LayoutInflater layoutInflater;
    ItemClickListener clickListener;

    public MyRecyclerviewAdapter(Context context, List<vehicle> vehicles) {
        this.layoutInflater = LayoutInflater.from(context);
        this.vehiclesList = vehicles;
    }

    public interface ItemClickListener {
        void onItemClick(View view, int position);
    }

    void setClickListener(ItemClickListener itemClickListener) {
       clickListener = itemClickListener;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = layoutInflater.inflate(R.layout.vehicle_row_layout, parent, false);
        return new MyViewHolder(view);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.vehicleName.setText(vehiclesList.get(position).getVehicleName());
        holder.vehiclePrice.setText("€" + (vehiclesList.get(position).getVehiclePrice()));
        Glide.with(holder.itemView.getContext())
                .load(vehiclesList.get(position).getVehicleImage())
                .into(holder.vehicleImageView);
    }

    @Override
    public int getItemCount() {
        return vehiclesList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        ImageView vehicleImageView;
        TextView vehicleName;
        TextView vehiclePrice;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            vehicleImageView = itemView.findViewById(R.id.vehicleImageView);
            vehicleName = itemView.findViewById(R.id.vehicleName);
            vehiclePrice = itemView.findViewById(R.id.vehiclePrice);
            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View view) {
            if (clickListener != null)
                clickListener.onItemClick(view, getAdapterPosition());
        }
    }
}
