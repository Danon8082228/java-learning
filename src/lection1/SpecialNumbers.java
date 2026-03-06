package lection1;

public class SpecialNumbers {
    public static void main(String[] args) {
        for (int i = 100; i <= 999; i++) {

            if (i % 10 == 0) {

                int sumOfOddDivisors = 0;

                for (int j = 1; j <= i; j++) {
                    if (i % j == 0) {
                        if (j % 2 != 0) {
                            sumOfOddDivisors = sumOfOddDivisors + j;
                        }
                    }
                }

                if (sumOfOddDivisors % 10 == 0) {
                    System.out.println(i);
                }
            }
        }
    }
}