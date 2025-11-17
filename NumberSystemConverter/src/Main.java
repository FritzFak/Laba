import java.util.Scanner;

public class Converter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Выберите систему счисления для ввода (1 - двоичная, 2 - восьмеричная, 3 - десятичная, 4 - шестнадцатеричная):");
        int inputBase = scanner.nextInt();
        System.out.println("Введите число:");
        String number = scanner.next();

        // Конвертация числа в десятичную систему
        int decimalNumber = convertToDecimal(number, inputBase);

        System.out.println("Выберите систему счисления для вывода (1 - двоичная, 2 - восьмеричная, 3 - десятичная, 4 - шестнадцатеричная):");
        int outputBase = scanner.nextInt();

        // Конвертация числа из десятичной системы в выходную систему
        String convertedNumber = convertFromDecimal(decimalNumber, outputBase);
        System.out.println("Результат: " + convertedNumber);
    }

    private static int convertToDecimal(String number, int base) {
        int decimalValue = 0;
        int power = 0;
        char[] digits = number.toCharArray();
        for (int i = digits.length - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(digits[i]);
            if (digit >= base || digit < 0) {
                throw new IllegalArgumentException("Некорректный символ для данной системы счисления");
            }
            decimalValue += digit * Math.pow(base, power);
            power++;
        }
        return decimalValue;
    }

    private static String convertFromDecimal(int number, int base) {
        if (base == 10) {
            return String.valueOf(number);
        } else if (base == 2) {
            return Integer.toBinaryString(number);
        } else if (base == 8) {
            return Integer.toOctalString(number);
        } else if (base == 16) {
            return Integer.toHexString(number).toUpperCase();
        } else {
            throw new IllegalArgumentException("Некорректная система счисления");
        }
    }
}