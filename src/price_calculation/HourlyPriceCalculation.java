package price_calculation;

public class HourlyPriceCalculation implements PriceCalculation{
    @Override
    public double calculatePrice(double time, enums.VehicleType vehicleType) {
        switch (vehicleType) {
            case BIKE:
                return time * 5;
            case CAR:
                return time * 10;
            default:
                return 0;
        }
    }
}
