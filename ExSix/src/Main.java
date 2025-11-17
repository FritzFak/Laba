import java.util.Random;

public class Main {
    public static void main(String[] args) {

        int rows = 5;
        int cols = 3;                    // размер матрицы. Стобцы
        double[][] matrix = new double[rows][cols];

        Random random = new Random();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = random.nextDouble() * 10 - 10;              // рандом -10 до 10
            }
        }

        System.out.println( " Матрица определена ");
        System.out.println( " Случайные значения: ");
        printMatrix(matrix);

        double[] geometricMeans = calculateGeometricMeans(matrix);

        System.out.println( " Среднее геометрическое положительных элементов в каждом столбце матрицы: ");
        for (int i = 0; i < geometricMeans.length; i++) {
            System.out.printf("Столбец %d: %.2f%n", i + 1, geometricMeans[i]);
        }
    }

    public static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            for (double value : row) {
                System.out.printf("%.2f ", value);
            }
            System.out.println();
        }
    }

    public static double[] calculateGeometricMeans(double[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double[] means = new double[cols];

        for (int j = 0; j < cols; j++) {           //без пустых элементов
            double product = 1.0;
            int count = 0;

            for (int i = 0; i < rows; i++) {
                if (matrix[i][j] > 0) {
                    product *= matrix[i][j];
                    count++;
                }
            }

            if (count > 0) {
                means[j] = Math.pow(product, 1.0 / count);
            } else {
                means[j] = 0.0;                 //  нет положительных элементов, то 0
            }
        }

        return means;
    }
}