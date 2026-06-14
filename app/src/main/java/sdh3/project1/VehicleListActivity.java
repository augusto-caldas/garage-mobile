package sdh3.project1;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class VehicleListActivity extends AppCompatActivity implements MyRecyclerviewAdapter.ItemClickListener {

    MyRecyclerviewAdapter mainAdapter;
    List<vehicle> vehicleList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.recyclerview_layout);

        // Getting passed variable
        Bundle extras = getIntent().getExtras();
        String userChoice = null;
        if (extras != null)
            userChoice = (String) extras.get("vehicleChoice");

        // Creating vehicle objects and saving it to list based on user choice
        if (userChoice != null) {
            switch (userChoice) {
                case "cars":
                    String[] carsNames = getResources().getStringArray(R.array.carsNames);
                    // Populating list with cars
                    vehicleList.add(
                            new vehicle(carsNames[0], R.string.donegal,
                                    R.drawable.ford_kuga, 12500, 2015)
                    );
                    vehicleList.add(
                            new vehicle(carsNames[1], R.string.cork,
                                    R.drawable.toyota_ae86, 22000, 1986)
                    );
                    vehicleList.add(
                            new vehicle(carsNames[2], R.string.meath,
                                    R.drawable.subaru_impreza, 19000, 2008)
                    );
                    vehicleList.add(
                            new vehicle(carsNames[3], R.string.dublin,
                                    R.drawable.volvo_xc60, 22500, 2016)
                    );
                    vehicleList.add(
                            new vehicle(carsNames[4], R.string.antrim,
                                    R.drawable.land_rover_defender, 32000, 2011)
                    );
                    vehicleList.add(
                            new vehicle(carsNames[5], R.string.dublin,
                                    R.drawable.suzuki_swift, 6000, 2014)
                    );
                    vehicleList.add(
                            new vehicle(carsNames[6], R.string.dublin,
                                    R.drawable.bmw_320d, 11450, 2013)
                    );
                    vehicleList.add(
                            new vehicle(carsNames[7], R.string.kildare,
                                    R.drawable.skoda_octavia, 6950, 2012)
                    );
                    vehicleList.add(
                            new vehicle(carsNames[8], R.string.dublin,
                                    R.drawable.volvo_s40, 3450, 2009)
                    );
                    break;
                case "bikes":
                    String[] bikesNames = getResources().getStringArray(R.array.bikesNames);
                    // Populating list with bikes
                    vehicleList.add(
                            new vehicle(bikesNames[0], R.string.dublin,
                                    R.drawable.yamaha_mt70, 6500, 2017)
                    );
                    vehicleList.add(
                            new vehicle(bikesNames[1], R.string.sligo,
                                    R.drawable.yamaha_fazer_600, 1500, 2001)
                    );
                    vehicleList.add(
                            new vehicle(bikesNames[2], R.string.dublin,
                                    R.drawable.honda_cbf1000, 5850, 2017)
                    );
                    vehicleList.add(
                            new vehicle(bikesNames[3], R.string.carlow,
                                    R.drawable.suzuki_gsxr, 3000, 2003)
                    );
                    vehicleList.add(
                            new vehicle(bikesNames[4], R.string.tipperary,
                                    R.drawable.harley_davidson, 9000, 2007)
                    );
                    break;
                default:
                    String[] otherNames = getResources().getStringArray(R.array.otherNames);
                    // Populating list with others
                    vehicleList.add(
                            new vehicle(otherNames[0], R.string.monaghan,
                                    R.drawable.scania_r450, 24500, 2017)
                    );
                    vehicleList.add(
                            new vehicle(otherNames[1], R.string.armagh,
                                    R.drawable.actros_2545, 63750, 2021)
                    );
                    vehicleList.add(
                            new vehicle(otherNames[2], R.string.armagh,
                                    R.drawable.volvo_fh500, 25000, 2018)
                    );
                    vehicleList.add(
                            new vehicle(otherNames[3], R.string.armagh,
                                    R.drawable.kone_sliding_trailer, 9750, 2012)
                    );
                    break;
            }
        }

        // Setting recyclerview
        RecyclerView recyclerView = findViewById(R.id.recyclerview);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        mainAdapter = new MyRecyclerviewAdapter(this, vehicleList);
        mainAdapter.setClickListener(this);
        recyclerView.setAdapter(mainAdapter);

        // Setting return button
        FloatingActionButton returnPageButton;
        returnPageButton = findViewById(R.id.returnPageButton);
        returnPageButton.setOnClickListener(view -> finish());
    }

    @Override
    public void onItemClick(View view, int position) {
        // Sending vehicle clicked to VehicleDescriptionActivity
        Intent send = new Intent(
                VehicleListActivity.this, VehicleDescriptionActivity.class
        );
        send.putExtra("vehicleToDescribe", vehicleList.get(position));
        startActivity(send);
    }
}