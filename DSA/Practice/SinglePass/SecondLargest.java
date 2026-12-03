package DSA.Practice.SinglePass;

public class SecondLargest {
    public static void main(String[] args) {
        // int[] arr = { 10, 5, 20, 8, 20 };
        int[] arr = { 10, 10, 10 };
        System.out.println("The Second Largest Element is : " + findSecondLargestElement(arr));
    }

    static int findSecondLargestElement(int[] arr) {

        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("We must have 2 elements to find 2nd largest");
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num < largest) {
                secondLargest = num;
            }

            if(secondLargest == Integer.MIN_VALUE){
                throw new IllegalArgumentException("There is no 2nd Largest element in the given array");
            }
        }

        return secondLargest;
    }
}
