package sdh3.project1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setting buttons
        RadioButton cars, bikes, others;
        Button start;
        cars = findViewById(R.id.carsRadioButton);
        bikes = findViewById(R.id.bikesRadioButton);
        others = findViewById(R.id.othersRadioButton);
        start = findViewById(R.id.startButton);

        // Send list to second Activity based on user choice
        Intent sendToMainActivity2 = new Intent(
                MainActivity.this, VehicleListActivity.class
        );
        start.setOnClickListener(view -> {
            if (cars.isChecked()) {
                sendToMainActivity2.putExtra("vehicleChoice", "cars");
                startActivity(sendToMainActivity2);
            } else if (bikes.isChecked()) {
                sendToMainActivity2.putExtra("vehicleChoice", "bikes");
                startActivity(sendToMainActivity2);
            } else if (others.isChecked()) {
                sendToMainActivity2.putExtra("vehicleChoice", "others");
                startActivity(sendToMainActivity2);
            } else
                Toast.makeText(getApplicationContext(),
                        getResources().getText(R.string.chooseOption), Toast.LENGTH_SHORT).show();
        });
    }
}