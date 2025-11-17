

import java.util.Scanner;

public class LabaTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите значение X (в радианах): ");
        double X = scanner.nextDouble();

        System.out.print("Введите значение Y (в радианах): ");
        double Y = scanner.nextDouble();

        int n = 10;
        double p = 1.0;

        for (int i = 1; i <= n; i++) {
            double cosValue;
            double sinValue;

            if (i % 2 == 1) { //нечетный
                cosValue = Math.pow(Math.cos(X), 1 + (i - 1) / 2); // 1, 4, 5, ... = 1 + (i - 1) / 2
                sinValue = Math.pow(Math.sin(Y), 2 + (i - 1)); // 2, 3, 6, ... = 2 + (i - 1)
            } else { //индекс четный
                cosValue = Math.pow(Math.cos(X), 2 + (i - 2) / 2); // 2, 4, 5, ... = 2 + (i - 2) / 2
                sinValue = Math.pow(Math.sin(Y), 2 + (i - 1)); // 2, 3, 6, ... = 2 + (i - 1)
            }

            double term = (cosValue * sinValue) / (i * (i + 1));

            if (i % 2 == 0) { //четный
                p += term;
            } else { //нечетный
                p -= term;
            }
        }

        System.out.printf("Результат p: %.6f%n", p);

        scanner.close();
    }
}
