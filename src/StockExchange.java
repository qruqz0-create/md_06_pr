import java.util.*;

public class StockExchange implements ISubject {

    private Map<String, List<IObserver>> observers = new HashMap<>();
    private Map<String, Double> stocks = new HashMap<>();

    @Override
    public void addObserver(String stockName, IObserver observer) {
        observers.computeIfAbsent(stockName, k -> new ArrayList<>()).add(observer);
        System.out.println("Подписка добавлена на " + stockName);
    }

    @Override
    public void removeObserver(String stockName, IObserver observer) {
        if (observers.containsKey(stockName)) {
            observers.get(stockName).remove(observer);
            System.out.println("Подписка удалена с " + stockName);
        }
    }

    @Override
    public void notifyObservers(String stockName, double price) {
        if (observers.containsKey(stockName)) {
            for (IObserver observer : observers.get(stockName)) {
                observer.update(stockName, price);
            }
        }
    }

    public void setStockPrice(String stockName, double price) {
        stocks.put(stockName, price);
        System.out.println("Цена акции " + stockName + " изменилась на " + price);
        notifyObservers(stockName, price);
    }
}
