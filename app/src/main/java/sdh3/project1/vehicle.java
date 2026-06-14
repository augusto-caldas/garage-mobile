package sdh3.project1;

import java.io.Serializable;

public class vehicle implements Serializable {
    private final String vehicleName;
    private final int vehicleCounty;
    private final int vehicleImage;
    private final int vehiclePrice;
    private final int vehicleYear;


    public vehicle(String name, int countyId, int imageId, int price, int year){
        vehicleName = name;
        vehicleCounty = countyId;
        vehicleImage = imageId;
        vehiclePrice = price;
        vehicleYear = year;
    }

    public String getVehicleName() {
        return vehicleName;
    }
    public int getVehicleCounty() {
        return vehicleCounty;
    }
    public int getVehicleImage() {
        return vehicleImage;
    }
    public int getVehiclePrice() {
        return vehiclePrice;
    }
    public int getVehicleYear() {
        return vehicleYear;
    }
}
