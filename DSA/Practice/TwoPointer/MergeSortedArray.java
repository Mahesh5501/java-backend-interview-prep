package DSA.Practice.TwoPointer;

import java.util.*;

public class MergeSortedArray {
    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 3 };
        int[] arr2 = { 2, 5, 6 };

        System.out.println("Using Brute Force : " + Arrays.toString(mergeSortedArrayBruteForce(arr1, arr2)));
        System.out.println("Using Two Pointers : " + Arrays.toString(mergeSortedArrayTwoPointers(arr1, arr2)));

    }

    static int[] mergeSortedArrayBruteForce(int[] arr1, int[] arr2) {

        int[] result = new int[arr1.length + arr2.length];

        for (int i = 0; i < arr1.length; i++) {
            result[i] = arr1[i];
        }

        for (int j = 0; j < arr2.length; j++) {
            result[arr1.length + j] = arr2[j];
        }

        Arrays.sort(result);
        return result;
    }

    static int[] mergeSortedArrayTwoPointers(int[] arr1, int[] arr2) {

        int[] result = new int[arr1.length + arr2.length];

        int i = 0, j = 0, k = 0;
        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }

        }
        while (i < arr1.length) {
            result[k++] = arr1[i++];
        }

        while (j < arr2.length) {
            result[k++] = arr2[j++];
        }

        return result;
    }
}
