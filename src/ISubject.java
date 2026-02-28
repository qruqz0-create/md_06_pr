public interface ISubject {
    void addObserver(String stockName, IObserver observer);
    void removeObserver(String stockName, IObserver observer);
    void notifyObservers(String stockName, double price);
}
