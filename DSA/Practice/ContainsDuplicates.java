package DSA.Practice;

import java.util.*;

public class ContainsDuplicates {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 1 };
        System.out.println("Using the Sorting : Is array containes duplicates? : " + isHavingDuplicates(arr));
        System.out.println("Using the HashSet : Is array containes duplicates? : " + isHavingDuplicates1(arr));
        System.out.println("Using the HashMap : Is array containes duplicates? : " + isHavingDuplicates2(arr));
    }

    static boolean isHavingDuplicates(int[] arr) {
        Arrays.sort(arr);

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1])
                return true;
        }

        return false;
    }

    static boolean isHavingDuplicates1(int[] arr){
        Set<Integer> set = new HashSet<>();

        for(int num : arr){
            if(!set.add(num)) return true;
        }
        return false;
    }

    static boolean isHavingDuplicates2(int[] arr){

        Map<Integer, Integer> map = new HashMap<>();

        for(int num : arr){
            int freqCount = map.getOrDefault(num, 0)+1;
            if(freqCount > 1){
                return true;
            }
            map.put(num, freqCount);
        }

        return false;
    }
}
