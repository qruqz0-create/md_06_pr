import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TravelBookingContext context = new TravelBookingContext();

        try {
            System.out.println("Введите расстояние:");
            double distance = scanner.nextDouble();

            System.out.println("Количество пассажиров:");
            int passengers = scanner.nextInt();

            scanner.nextLine();

            System.out.println("Класс обслуживания (economy/business):");
            String serviceClass = scanner.nextLine();

            System.out.println("Есть скидка? (true/false):");
            boolean discount = scanner.nextBoolean();

            System.out.println("Тип транспорта: 1-Самолет 2-Поезд 3-Автобус");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> context.setStrategy(new AirplaneStrategy());
                case 2 -> context.setStrategy(new TrainStrategy());
                case 3 -> context.setStrategy(new BusStrategy());
                default -> {
                    System.out.println("Неверный выбор транспорта");
                    return;
                }
            }

            double result = context.calculate(distance, serviceClass, passengers, discount);
            System.out.println("Итоговая стоимость: " + result);

        } catch (Exception e) {
            System.out.println("Ошибка ввода данных!");
        }
    }
}
