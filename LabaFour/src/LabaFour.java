import java.util.Scanner;

public class LabaFour {
    private double x1, y1, z1; //начало отрезка
    private double x2, y2, z2; //координаты конца отрезка

    // Конструктор
    public LabaFour(double x1, double y1, double z1, double x2, double y2, double z2) {
        this.x1 = x1;
        this.y1 = y1;
        this.z1 = z1;
        this.x2 = x2;
        this.y2 = y2;
        this.z2 = z2;
    }

    //длина отрезка
    public double length() {
        return Math.sqrt(Math.pow(x2 - x1, 2) +
                Math.pow(y2 - y1, 2) +
                Math.pow(z2 - z1, 2));
    }

    //вычисление расстояния от начала координат до начала отрезка
    public double distanceFromOriginStart() {
        return Math.sqrt(Math.pow(x1, 2) + Math.pow(y1, 2) + Math.pow(z1, 2));
    }

    //вычисление расстояния от начала координат до конца отрезка
    public double distanceFromOriginEnd() {
        return Math.sqrt(Math.pow(x2, 2) + Math.pow(y2, 2) + Math.pow(z2, 2));
    }

    //ввод и вывод данных
    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите координаты начала отрезка (x1, y1, z1): ");
        this.x1 = scanner.nextDouble();
        this.y1 = scanner.nextDouble();
        this.z1 = scanner.nextDouble();

        System.out.println("Введите координаты конца отрезка (x2, y2, z2): ");
        this.x2 = scanner.nextDouble();
        this.y2 = scanner.nextDouble();
        this.z2 = scanner.nextDouble();
    }

    public void output() {
        System.out.printf("Координаты начала отрезка: (%.2f, %.2f, %.2f)\n", x1, y1, z1);
        System.out.printf("Координаты конца отрезка: (%.2f, %.2f, %.2f)\n", x2, y2, z2);
        System.out.printf("Длина отрезка: %.2f\n", length());
        System.out.printf("Расстояние от начала координат до начала отрезка: %.2f\n", distanceFromOriginStart());
        System.out.printf("Расстояние от начала координат до конца отрезка: %.2f\n", distanceFromOriginEnd());
    }

    public static void main(String[] args) {
        LabaFour segment = new LabaFour(0, 0, 0, 0, 0, 0);
        segment.input(); //ввод
        segment.output(); //вывод
    }
}