package DSA.Practice.SlidingWindow;

public class MinimumLengthSubArraySum {
    public static void main(String[] args) {
        int[] nums = { 2, 3, 1, 2, 4, 3 };
        int targetSum = 7;

        System.out.println("Brute Force:   " + minSubArrayLenBruteForce(targetSum, nums));
        System.out.println("Sliding Window:  " + minSubArrayLenSlidingWindow(targetSum, nums));
    }

    static int minSubArrayLenBruteForce(int targetSum, int[] nums) {
        int minLen = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int currentSum = 0;
            for (int j = i; j < nums.length; j++) {
                currentSum += nums[j];

                if (currentSum >= targetSum) {
                    minLen = Math.min(minLen, j - i + 1);
                    break;
                }
            }
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }

    static int minSubArrayLenSlidingWindow(int targetSum, int[] nums) {

        int minLen = Integer.MAX_VALUE;
        int left = 0;
        int sum = 0;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];

            while (sum >= targetSum) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left++];
            }
        }

        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}
