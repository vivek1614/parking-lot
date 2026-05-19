package price_calculation;

public class PriceCalculationFactory {
    public static PriceCalculation getPriceCalculation(String priceCalculation) {
        if(priceCalculation.equalsIgnoreCase("fixed")){
            return new FixedPriceCalculation();
        } else if(priceCalculation.equalsIgnoreCase("hourly")){
            return new HourlyPriceCalculation();
        }
        return null;
    }
}
