package DSA.Practice.TwoPointer;

import java.util.*;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = { 2, 7, 11, 15 };
        int target = 9;

        System.out.println("Using BruteForce : " + Arrays.toString(find2Sum(arr, target)));
        System.out.println("Using HashMap(Compliment) : " + Arrays.toString(find2SumHashmap(arr, target)));
        System.out.println("Using TwoPointers : " + Arrays.toString(find2SumTwoPointers(arr, target)));

    }

    static int[] find2Sum(int[] arr, int target) {

        if (arr == null || arr.length < 1)
            return new int[] { -1, -1 };

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (target == arr[i] + arr[j])
                    return new int[] { i, j };
            }
        }

        return new int[] { -1, -1 };
    }

    static int[] find2SumHashmap(int[] arr, int target) {

        if (arr == null || arr.length < 1) {
            return new int[] { -1, -1 };
        }

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int needed = target - arr[i];

            if (map.containsKey(needed)) {
                return new int[] { map.get(needed), i };
            }
            map.put(arr[i], i);
        }

        return new int[] { -1, -1 };
    }

    static int[] find2SumTwoPointers(int[] arr, int target) {

        if (arr == null || arr.length < 1) {
            return new int[] { -1, -1 };
        }

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int currentSum = arr[left] + arr[right];

            if (currentSum == target)
                return new int[] { left, right };
            else if (currentSum < target)
                left++;
            else
                right--;
        }

        return new int[] { -1, -1 };
    }
}
