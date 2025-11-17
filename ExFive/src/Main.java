import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        int n = 4;                        // размер массива
        int[] x = new int[n];

        Random random = new Random();
        for (int i = 0; i < n; i++) {
            x[i] = random.nextInt(11);
        }

        System.out.print("Дан массив x(n): ");
        System.out.println(Arrays.toString(x));

        List<Integer> yList = new ArrayList<>();
        for (int value : x) {
            if (value > 3) {
                yList.add(value);
            }
        }

        int[] y = new int[yList.size()];
        for (int i = 0; i < yList.size(); i++) {
            y[i] = yList.get(i);
        }

        selectionSort(y);

        System.out.print("Элементы массива х, большие 3, в y(n): ");
        System.out.println(Arrays.toString(y));
    }

    public static void selectionSort(int[] array) {
        int n = array.length;

        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {           // выбор и перестановка по возрастанию
                int temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;
            }
        }
    }
}