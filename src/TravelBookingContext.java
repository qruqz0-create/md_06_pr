public class TravelBookingContext {

    private ICostCalculationStrategy strategy;

    public void setStrategy(ICostCalculationStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(double distance, String serviceClass, int passengers, boolean hasDiscount) {

        if (strategy == null) {
            throw new IllegalStateException("Стратегия не выбрана!");
        }

        return strategy.calculateCost(distance, serviceClass, passengers, hasDiscount);
    }
}
