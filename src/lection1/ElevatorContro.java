package lection1;

import java.util.Scanner;

class ElevatorContro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalWeight = 0;
        int peopleCount = 0;
        String stopReason = "";

        while (true) {
            System.out.print("Введите вес очередного человека: ");
            int currentWeight = sc.nextInt();

            if (peopleCount + 1 > 6) {
                stopReason = "Превышено количество людей";
                break;
            }

            if (totalWeight + currentWeight > 450) {
                stopReason = "Превышен максимальный вес";
                break;
            }

            peopleCount = peopleCount + 1;
            totalWeight = totalWeight + currentWeight;
        }

        System.out.println("Итого:");
        System.out.println("Количество людей: " + peopleCount);
        System.out.println("Общий вес: " + totalWeight);
        System.out.println("Причина остановки: " + stopReason);
    }
}