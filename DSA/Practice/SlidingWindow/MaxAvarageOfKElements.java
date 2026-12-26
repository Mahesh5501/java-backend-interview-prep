package DSA.Practice.SlidingWindow;

public class MaxAvarageOfKElements {
    public static void main(String[] args) {
        int[] nums = { 1, 12, -5, -6, 50, 3 };
        int k = 4;

        System.out.println("Brute Force:    " + findMaxAverageBruteForce(nums, k));
        System.out.println("Sliding Window: " + findMaxAverageSlidingwindow(nums, k));
    }

    static double findMaxAverageBruteForce(int[] nums, int k) {
        double maxAvg = Double.NEGATIVE_INFINITY;

        for (int i = 0; i < nums.length - k; i++) {
            int sum = 0;

            for (int j = i; j < i + k; j++) {
                sum += nums[j];
            }
            maxAvg = Math.max(maxAvg, (double) sum / k);
        }
        return maxAvg;
    }

    static double findMaxAverageSlidingwindow(int[] nums, int k) {

        double maxAvg = Double.NEGATIVE_INFINITY;
        int left = 0;
        int currentSum = 0;

        for (int right = 0; right < nums.length; right++) {
            currentSum += nums[right];

            if (right - left + 1 == k) {
                maxAvg = Math.max(maxAvg, (double) currentSum / k);
                currentSum -= nums[left++];
            }
        }

        return maxAvg;
    }
}
