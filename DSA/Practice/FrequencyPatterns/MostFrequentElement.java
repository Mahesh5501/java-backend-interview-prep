package DSA.Practice.FrequencyPatterns;

import java.util.*;

public class MostFrequentElement {
    public static void main(String[] args) {
        int[] nums = { 1, 3, 2, 3, 4, 1, 3, 3 };
        System.out.println("Most Frequent Element : " + findMostFrequentElement(nums));

        System.out.println("Most Frequent Element (Optimal) : " + findMostFrequentElementHashMap(nums));
    }

    static int findMostFrequentElement(int[] nums) {
        if (nums == null || nums.length == 0)
            throw new IllegalArgumentException("Array is empty");
        ;

        Map<Integer, Integer> freqMap = new HashMap<>();

        int maxCount = 0;
        int mostFreqElement = nums[0];

        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFreqElement = entry.getKey();
            }
        }

        return mostFreqElement;
    }

    static int findMostFrequentElementHashMap(int[] nums) {

        if (nums == null || nums.length == 0)
            throw new IllegalArgumentException("Array is empty");
        ;

        Map<Integer, Integer> freqMap = new HashMap<>();
        int maxCount = 0;
        int mostFreqElement = nums[0];
        for (int num : nums) {
            int count = freqMap.getOrDefault(num, 0) + 1;
            freqMap.put(num, count);

            if (count > maxCount) {
                maxCount = count;
                mostFreqElement = num;
            }
        }

        return mostFreqElement;
    }
}
