package DSA.Practice.TwoPointer;

import java.util.*;

public class RemoveDuplicatedFromSortedArray {
    public static void main(String[] args) {
        int[] arr = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };
        int[] arr1 = arr.clone();
        System.out.println("Using Brute Force : " + Arrays.toString(removeDuplicatesFromSortedArrayBrute(arr)));
        System.out.println("Using Two Pointers : " + Arrays.toString(removeDuplicatesFromSortedArrayTwoPointers(arr1)));

    }

    static int[] removeDuplicatesFromSortedArrayBrute(int[] arr) {

        Set<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int index = 0;
        for (int num : set) {
            arr[index++] = num;
        }

        while (index < arr.length) {
            arr[index++] = 0;
        }

        return arr;
    }

    static int[] removeDuplicatesFromSortedArrayTwoPointers(int[] arr) {

        int left = 0;
        for (int right = 0; right < arr.length; right++) {
            if (arr[left] != arr[right]) {
                arr[++left] = arr[right];
            }

        }

        while (left < arr.length - 1) {
            arr[++left] = 0;
        }

        return arr;
    }
}
