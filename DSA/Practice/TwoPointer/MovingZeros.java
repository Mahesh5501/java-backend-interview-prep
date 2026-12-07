package DSA.Practice.TwoPointer;

import java.util.*;

public class MovingZeros {
    public static void main(String[] args) {
        int[] example = { 0, 1, 0, 3, 12 };

        System.out.println("Using Brute Force : " + Arrays.toString(movingZerosBrute(example)));
        System.out.println("Using Two Pointers : " + Arrays.toString(movingZerosTwoPointer(example)));

    }

    static int[] movingZerosBrute(int[] arr) {

        int[] temp = new int[arr.length];
        int idx = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                temp[idx++] = arr[i];
            }
        }

        for (int i = 0; i < arr.length; i++) {
            arr[i] = temp[i];
        }

        return arr;
    }

    static int[] movingZerosTwoPointer(int[] arr) {

        int left = 0;

        for (int right = 0; right < arr.length; right++) {

            if (arr[right] != 0) {
                arr[left++] = arr[right];
            }

        }

        while (left < arr.length) {
            arr[left++] = 0;
        }

        return arr;
    }
}
