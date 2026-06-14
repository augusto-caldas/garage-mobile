package sdh3.project1;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

public class VehicleDescriptionActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.vehicle_description_layout);

        // Getting passed variable
        Bundle extras = getIntent().getExtras();
        vehicle vehicleToDescribe = null;
        if (extras != null)
            vehicleToDescribe = (vehicle) extras.get("vehicleToDescribe");

        // Setting fields to print vehicle information
        ImageView vehicleImage;
        TextView printName, printCounty, printYear, printPrice;
        vehicleImage = findViewById(R.id.vehicleImageDescription);
        printName = findViewById(R.id.vehicleNameDescription);
        printCounty = findViewById(R.id.vehicleCountyDescription);
        printYear = findViewById(R.id.vehicleYearDescription);
        printPrice = findViewById(R.id.vehiclePriceDescription);

        // Load vehicle information
        if (vehicleToDescribe != null) {
            Glide.with(this)
                    .load(vehicleToDescribe.getVehicleImage())
                    .into(vehicleImage);
            printName.setText(vehicleToDescribe.getVehicleName());
            printCounty.setText("Location: " + getResources().getString(vehicleToDescribe.getVehicleCounty()));
            printYear.setText("Year: " + (vehicleToDescribe.getVehicleYear()));
            printPrice.setText("Price: €" + (vehicleToDescribe.getVehiclePrice()));
        }

        // Setting button menu
        Button returnToListButton, goToHomeButton, websiteButton;
        returnToListButton = findViewById(R.id.returnToList);
        goToHomeButton = findViewById(R.id.returnToHome);
        websiteButton = findViewById(R.id.goToWebpage);

        // Sending to location based on which button the user clicked
        returnToListButton.setOnClickListener(view -> finish());
        goToHomeButton.setOnClickListener(view -> startActivity(new Intent(VehicleDescriptionActivity.this, MainActivity.class)));
        websiteButton.setOnClickListener(view -> startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(getResources().getString(R.string.websiteUrl)))));
    }
}