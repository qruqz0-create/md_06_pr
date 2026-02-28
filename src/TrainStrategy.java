public class TrainStrategy implements ICostCalculationStrategy {

    @Override
    public double calculateCost(double distance, String serviceClass, int passengers, boolean hasDiscount) {

        double basePrice = distance * 0.3;

        if (serviceClass.equalsIgnoreCase("business")) {
            basePrice *= 1.3;
        }

        if (hasDiscount) {
            basePrice *= 0.9;
        }

        return basePrice * passengers;
    }
}
