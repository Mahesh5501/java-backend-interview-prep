package DSA.Practice.TwoPointer;

import java.util.*;

public class ThreeSumUniqueTriplet {
    public static void main(String[] args) {
        int[] arr = { -1, 0, 1, 2, -4, -1 };
        System.out.println("Using BruteForce : " + find3SumUniqueTriplets(arr));
        System.out.println("Using TwoPointer : " + find3SumUniqueTripletsTwoPointer(arr));
    }

    static List<List<Integer>> find3SumUniqueTriplets(int[] arr) {
        Set<List<Integer>> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                for (int k = j + 1; k < arr.length; k++) {
                    int sum = arr[i] + arr[j] + arr[k];
                    if (sum == 0) {
                        List<Integer> tuple = Arrays.asList(arr[i], arr[j], arr[k]);
                        Collections.sort(tuple);
                        set.add(tuple);
                    }
                }
            }
        }

        return new ArrayList<>(set);
    }

    static List<List<Integer>> find3SumUniqueTripletsTwoPointer(int[] arr) {

        Arrays.sort(arr);
        List<List<Integer>> outList = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0)
                break;
            
            if (i > 0 && arr[i] == arr[i - 1])
                continue;

            int left = i + 1;
            int right = arr.length - 1;
            int needed = -arr[i];

            while (left < right) {
                int currentSum = arr[left] + arr[right];
                if (needed == currentSum) {
                    outList.add(Arrays.asList(arr[i], arr[left], arr[right]));
                    left++;
                    right--;

                    while (left < right && arr[left] == arr[left - 1])
                        left++;
                    while (left < right && arr[right] == arr[right - 1])
                        right--;

                } else if (currentSum < needed)
                    left++;
                else
                    right--;
            }
        }

        return outList;
    }
}
