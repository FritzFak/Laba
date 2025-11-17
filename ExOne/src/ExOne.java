import java.util.Scanner;

public class ExOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите X: ");
        double x = sc.nextDouble();

        System.out.print("Введите Y: ");
        double y = sc.nextDouble();

        if (x * y > 100) {
            System.out.println("Удвоенный куб первого числа: " + (2 * x * x * x));
            System.out.println("Второе число разделить на 2: " + (y / 2));
        } else {
            System.out.println("Произведение чисел не больше 100.");
        }
    }
}