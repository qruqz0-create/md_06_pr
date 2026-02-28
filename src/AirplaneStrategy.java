public class AirplaneStrategy implements ICostCalculationStrategy {

    @Override
    public double calculateCost(double distance, String serviceClass, int passengers, boolean hasDiscount) {

        double basePrice = distance * 0.5;

        if (serviceClass.equalsIgnoreCase("business")) {
            basePrice *= 1.5;
        }

        if (hasDiscount) {
            basePrice *= 0.8;
        }

        return basePrice * passengers;
    }
}
