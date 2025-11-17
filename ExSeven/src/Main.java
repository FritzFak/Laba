import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int n = 4;                          // квадратная матрица (n x n)
        int[][] matrix = new int[n][n];

        Random random = new Random();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = random.nextInt(21) - 10;            // рандомные  от -10 до 10
            }
        }

        System.out.println("Квадратная матрица: ");
        printMatrix(matrix);

        double average = calculateAverageAboveMainDiagonal(matrix);

        System.out.printf("Среднее арифметическое положительных элементов выше главной диагонали: %.2f%n", average);
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.printf("%3d ", value);
            }
            System.out.println();
        }
    }

    public static double calculateAverageAboveMainDiagonal(int[][] matrix) {
        int n = matrix.length;
        int sum = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {                         //  выше главной диагонали только положительные
                if (matrix[i][j] > 0) {
                    sum += matrix[i][j];
                    count++;
                }
            }
        }

        if (count > 0) {
            return (double) sum / count;           // на количество
        } else {
            return 0.0;                          // нет положительных, то вывод 0
        }
    }
}