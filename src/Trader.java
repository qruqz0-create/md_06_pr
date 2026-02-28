public class Trader implements IObserver {

    @Override
    public void update(String stockName, double price) {
        System.out.println("Трейдер получил обновление: " + stockName + " = " + price);
    }
}