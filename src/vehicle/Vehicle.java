package vehicle;

import entity.Sport;
import enums.VehicleType;

public class Vehicle {
    String vehicleNumber;
    VehicleType vehicleType;

    public Vehicle(String vehicleNumber, VehicleType vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void park(Sport sport) {
        sport.setAvailable(false);
    }

    public void leave(Sport sport) {
        sport.setAvailable(true);
    }
}
