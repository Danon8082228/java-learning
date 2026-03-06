package lection1;

import java.util.ArrayList;

public class Array {
    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30);
        list1.add(40);
        list1.add(50);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(30);
        list2.add(50);
        list2.add(70);

        ArrayList<Integer> result = new ArrayList<>();

        for (Integer number : list1) {
            if (!list2.contains(number)) {
                result.add(number);
            }
        }

        System.out.println("Значения, которые есть в первом, но нет во втором:");
        System.out.println(result);
    }
}