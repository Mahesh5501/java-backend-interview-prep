package DSA.Practice.TwoPointer;

public class ContainerWithMostWater {
    public static void main(String[] args) {
        int[] height = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };

        System.out.println("Using Brute Force Maximum Area: " + maxAreaBruteForce(height));
        System.out.println("Using Two Pointers Maximum Area: " + maxAreaTwoPointers(height));
    }

    static int maxAreaBruteForce(int[] arr) {

        int maxArea = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                int width = j - i;
                int height = Math.min(arr[i], arr[j]);
                int currentArea = width * height;

                maxArea = Math.max(maxArea, currentArea);
            }
        }
        return maxArea;
    }

    static int maxAreaTwoPointers(int[] arr) {

        int left = 0;
        int right = arr.length - 1;
        int maxArea = 0;

        while (left < right) {
            int width = right - left;
            int height = Math.min(arr[left], arr[right]);
            int currentArea = width * height;

            maxArea = Math.max(maxArea, currentArea);

            if (arr[left] < arr[right])
                left++;
            else
                right--;
        }
        return maxArea;
    }
}
