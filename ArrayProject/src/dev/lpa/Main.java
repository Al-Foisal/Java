package dev.lpa;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Random;

public class Main {
    public static void main (String[] args) {
        int[] n = getRandomNumbers(10);
        System.out.println(Arrays.toString(n));
        Arrays.sort(n);
        int[] decendingOrder = getDecendingOrder(n);
        System.out.println(Arrays.toString(decendingOrder));
    }

    public static int[] getRandomNumbers (int len) {
        Random random = new Random();
        int[] newInt = new int[len];

        for (int i = 0; i < len; i++) {
            newInt[i] = random.nextInt(132);
        }
        return newInt;
    }

    public static int[] getDecendingOrder (int[] arr) {
        int[] sortedArray = arr;
        boolean flag = true;
        int temp;

        while (flag) {
            flag = false;
            for (int i = 0; i < sortedArray.length - 1; i++) {
                if (sortedArray[i] < sortedArray[i + 1]) {
                    temp = sortedArray[i];
                    sortedArray[i] = sortedArray[i + 1];
                    sortedArray[i + 1] = temp;
                    flag = true;

                }
            }
        }
        return sortedArray;
    }
}
