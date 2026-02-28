public class BusStrategy implements ICostCalculationStrategy {

    @Override
    public double calculateCost(double distance, String serviceClass, int passengers, boolean hasDiscount) {

        double basePrice = distance * 0.2;

        if (hasDiscount) {
            basePrice *= 0.85;
        }

        return basePrice * passengers;
    }
}