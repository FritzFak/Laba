import java.util.Random;

public class Main {
    public static void main(String[] args) {

        int size = 10; // размер массива изменяемый
        int[] array = new int[size];

        Random random = new Random();
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(201) - 100; // рандом от -100 до 100
        }

        System.out.print(" массив: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();

        int signChangeCount = countSignChanges(array);

        System.out.println("знак меняется: " + signChangeCount + " раз");
    }

    public static int countSignChanges(int[] array) {
        int count = 0;

        for (int i = 1; i < array.length; i++) {
            if ((array[i - 1] > 0 && array[i] < 0) || (array[i - 1] < 0 && array[i] > 0)) {
                count++;
            }
        }
        return count;
    }
}