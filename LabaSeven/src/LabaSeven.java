
public class LabaSeven {
    public static void main(String[] args) {
        // Создаем объект класса Human
        Human human = new Human("Alice");
        human.Display();
        System.out.println("Сумма: " + human.Plus(5, 3));
        System.out.println("Разность: " + human.Minus(5, 3));

        // Создаем объект класса Car
        Car car = new Car("Tesla Model S");
        car.Display();
        System.out.println("Сумма: " + car.Plus(20, 10));
        System.out.println("Разность: " + car.Minus(20, 10));
    }
}