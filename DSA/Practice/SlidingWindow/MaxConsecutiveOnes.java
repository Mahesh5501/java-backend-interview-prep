package DSA.Practice.SlidingWindow;

public class MaxConsecutiveOnes {
    public static void main(String[] args) {
        int[] nums = { 1, 1, 0, 1, 0, 0, 1 };
        int k = 2;

        System.out.println("Brute:  " + longestOnesBruteForce(nums.clone(), k));
        System.out.println("Window: " + longestOnesSlidingWindow(nums.clone(), k));
    }

    static int longestOnesBruteForce(int[] nums, int k) {
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            int zeroCount = 0;
            for (int j = i; j < nums.length; j++) {
                if (nums[j] == 0)
                    zeroCount++;
                if (zeroCount > k)
                    break;
                maxLen = Math.max(maxLen, j - i + 1);
            }
        }

        return maxLen;
    }

    static int longestOnesSlidingWindow(int[] nums, int k) {
        int maxLen = 0;
        int left = 0;
        int zeroCount = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0)
                zeroCount++;
            while (zeroCount > k) {
                if (nums[left] == 0)
                    zeroCount--;
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}
