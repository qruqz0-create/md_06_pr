public class MainObserver {
    public static void main(String[] args) {

        StockExchange exchange = new StockExchange();

        Trader trader = new Trader();
        TradingRobot robot = new TradingRobot(100);

        exchange.addObserver("AAPL", trader);
        exchange.addObserver("AAPL", robot);
        exchange.addObserver("GOOG", trader);

        exchange.setStockPrice("AAPL", 90);
        exchange.setStockPrice("AAPL", 120);
        exchange.setStockPrice("GOOG", 150);
    }
}