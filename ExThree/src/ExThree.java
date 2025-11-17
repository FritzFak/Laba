import java.util.Arrays;
import java.util.Scanner;

public class ExThree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ввод кол-ва эл-ов в массиве X: ");
        int n = scanner.nextInt();

        double[] X = new double[n];
        double[] Y = new double[n];
        double[] F = new double[n];

        System.out.println("Ввод эл-ов массива X:");
        for (int i = 0; i < n; i++) {
            System.out.print("X[" + i + "] = ");
            X[i] = scanner.nextDouble();
        }

        for (int i = 0; i < n; i++) {
            double x = X[i];//цикл фор для вычисления массивов Y и F

            if (x <= -3) {
                Y[i] = Math.pow(x, 3) + 1;
                F[i] = Math.exp(Math.sin(x));
            } else if (x <= 4) {
                Y[i] = x * (1 + Math.pow(2, 2));
                F[i] = Math.pow(x, 4);
            } else { // x > 4
                Y[i] = Math.tan(x);
                double tanX = Math.tan(x);

                if (tanX < 0) { // tanX >=0
                    System.out.println("Ошибка: tan(x) < 0 при вычислении корня для x=" + x);
                    F[i] = Double.NaN;
                } else {
                    F[i] = 5 * Math.sqrt(tanX); // по формуле условия
                }
            }
        }

        System.out.println("Массив Y: " + Arrays.toString(Y));
        System.out.println("Массив F: " + Arrays.toString(F));

        scanner.close();
    }
}