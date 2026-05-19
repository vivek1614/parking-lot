package price_calculation;

import enums.VehicleType;

public interface PriceCalculation {
    public double calculatePrice(double distance, VehicleType vehicleType);
}
