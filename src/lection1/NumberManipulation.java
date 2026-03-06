package lection1;
import java.util.Scanner;

public class NumberManipulation {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Введите трехзначное число: ");
        int number = input.nextInt(); // Читаем целое число [cite: 9]

        int hundreds = number / 100;
        int tens = (number / 10) % 10;
        int units = number % 10;

        int result;

        if (number > 500) {
            result = (units * 100) + (tens * 10) + hundreds;
        } else {
            result = (hundreds * 100) + (units * 10) + tens;
        }

        System.out.println("Результат: " + result);
    }
}
