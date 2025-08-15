
public class Converter {
    private static final String[] romanNumbers = {
            "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"
    };

    public static boolean isRoman(String value) {
        for (String roman : romanNumbers) {
            if (roman.equals(value)) {
                return true;
            }
        }
        return false;
    }

    public static int romanToArabic(String roman) {
        for (int i = 0; i < romanNumbers.length; i++) {
            if (romanNumbers[i].equals(roman)) {
                return i + 1;
            }
        }
        throw new RuntimeException("Ошибка: Некорректное римское число");
    }

    public static String arabicToRoman(int number) {
        if (number < 1 || number > 100) {
            throw new RuntimeException("Ошибка: Число вне диапазона римских чисел");
        }
        StringBuilder sb = new StringBuilder();
        int [] values = {100, 90, 50, 40, 10, 9, 5, 4, 1};
        String [] romans = {"C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
            for (int i = 0; i < values.length; i++) {
                while (number >= values[i]) {
                    number-= values[i];
                    sb.append(romans[i]);
                }
            }
        return sb.toString();
    }
}


