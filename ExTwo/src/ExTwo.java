import java.util.Scanner;

public class ExTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите a: ");
        double a = scanner.nextDouble();

        System.out.print("Введите b: ");
        double b = scanner.nextDouble();

        double max = Math.max(a, b - 5); //max
        double min = Math.min(1 - a, b);//min

        double numerator = 2 * max - 4 * min;
        double denominator = 3 + (max / min);

        double d = numerator / denominator;
        System.out.println("d = " + d);
    }
}