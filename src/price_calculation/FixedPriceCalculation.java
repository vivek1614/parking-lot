package price_calculation;

import enums.VehicleType;

public class FixedPriceCalculation implements PriceCalculation {
    @Override
    public double calculatePrice(double time, VehicleType vehicleType) {
        switch (vehicleType) {
            case BIKE:
                return 10;
            case CAR:
                return 20;
            default:
                return 0;
        }
    }
}
