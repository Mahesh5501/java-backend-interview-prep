package DSA.Practice.SlidingWindow;

public class MaximumSumOfKElements {
    public static void main(String[] args) {
        int[] arr = { 2, 1, 5, 1, 3, 2 };
        int k = 3;

        System.out.println("Brute Force : " + maxSumBruteForce(arr, k)); // 9
        System.out.println("Sliding Window : Grow / shrink: " + maxSumSlidingWindow(arr, k)); // 9
    }

    static int maxSumBruteForce(int[] nums, int k) {

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length - k; i++) {

            int currentSum = 0;
            for (int j = i; j < i + k; j++) {
                currentSum += nums[j];
            }
            maxSum = Math.max(currentSum, maxSum);

        }

        return maxSum;
    }

    static int maxSumSlidingWindow(int[] nums, int k) {

        int left = 0;
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int right = 0; right < nums.length; right++) {
            currentSum += nums[right];

            if (right - left + 1 == k) {
                maxSum = Math.max(maxSum, currentSum);
                currentSum -= nums[left++];
            }
        }

        return maxSum;
    }
}
