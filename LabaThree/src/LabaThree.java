
import java.util.Random;
import java.util.Scanner;

public class LabaThree {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        //размеры матрицы ввод
        System.out.print("Введите количество строк M: ");
        int M = scanner.nextInt();
        System.out.print("Введите количество столбцов N: ");
        int N = scanner.nextInt();

        //инициализация матрицы
        int[][] matrix = new int[M][N];

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                matrix[i][j] = random.nextInt(101); //рандомное от 0 до 100
            }
        }

        // 1
        System.out.println("1.Исходная матрица:");
        printMatrix(matrix);

        double[] columnAverages = new double[N];
        for (int j = 0; j < N; j++) {
            for (int i = 0; i < M; i++) {
                columnAverages[j] += matrix[i][j];
            }
            columnAverages[j] /= M; //среднее арифметическое для j-го столбца
        }
        //2
        System.out.println("2.Средние арифметические для каждого столбца:");
        for (int j = 0; j < N; j++) {
            System.out.printf("Столбец %d: %.2f%n", j + 1, columnAverages[j]);
        }

        int[][] resultMatrix = new int[M][N];
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                resultMatrix[i][j] = (matrix[i][j] % 2 == 0) ? 1 : 0; //четный - 1, нечетный - 0
            }
        }
        //3
        System.out.println("3.Результирующая матрица:");
        printMatrix(resultMatrix);

        scanner.close();
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.printf("%4d", value);
            }
            System.out.println();
        }
    }

    public static void printMatrix(double[] array) {
        for (double value : array) {
            System.out.printf("%.2f ", value);
        }
        System.out.println();
    }
}
