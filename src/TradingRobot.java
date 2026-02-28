public class TradingRobot implements IObserver {

    private double threshold;

    public TradingRobot(double threshold) {
        this.threshold = threshold;
    }

    @Override
    public void update(String stockName, double price) {
        if (price > threshold) {
            System.out.println("Робот продает акции " + stockName);
        } else {
            System.out.println("Робот покупает акции " + stockName);
        }
    }
}