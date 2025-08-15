
import java.util.Scanner;

public class Calculator {
    public static void calculate() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите необходимую операцию");
        String input = scanner.nextLine();

        String[] parts = input.split(" ");
        if (parts.length != 3) {
            System.out.println("Ошибка: Неверный формат ввода");
        }
        String first = parts[0];
        String second = parts[2];
        String operator = parts[1];

        boolean isFirstRoman = Converter.isRoman(first);
        boolean isSecondRoman = Converter.isRoman(second);

        if (isFirstRoman != isSecondRoman) {
            throw new RuntimeException ("Нельзя использовать одновременно арабские и римские цифры");
        }

        int num1 = 0;
        int num2 = 0;
        boolean isRoman = false;

        if (isFirstRoman) {
            num1 = Converter.romanToArabic(first);
            num2 = Converter.romanToArabic(second);
            isRoman = true;
        } else {
            try {
                num1 = Integer.parseInt(first);
                num2 = Integer.parseInt(second);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: Введены некорректные числа");
            }
        }

        if (num1 < 0 || num1 > 10 || num2 < 0 || num2 > 10) {
            throw new RuntimeException ("Ошибка: числа должны быть от 1 до 10 включительно!");
        }
        int result;
        switch (operator) {
            case ("+"):
                result = num1 + num2;
                break;
            case ("-"):
                result = num1 - num2;
                break;
            case ("*"):
                result = num1 * num2;
                break;
            case ("/"):
                if (num2 == 0) {
                    System.out.println("Ошибка: Деление на ноль!");
                    return;
                }
                result = num1 / num2;
                break;
            default:
                System.out.println("Ошибка: Неизвестный оператор");
                return;
        }
        if (isRoman) {
            if (result < 1) {
                throw new RuntimeException("Ошибка: В римской системе нет нуля и отрицательных чисел");
            }
            System.out.println("Результат " + Converter.arabicToRoman(result));
        } else {
            System.out.println("Результат: " + result);
        }
    }
}



