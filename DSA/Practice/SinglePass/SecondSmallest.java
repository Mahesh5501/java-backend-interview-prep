package DSA.Practice.SinglePass;

public class SecondSmallest {
    public static void main(String[] args) {
        int[] arr = { 10, 5, 20, 8, 20 };
        System.out.println("The Second Smallest Element is : " + findSecondSmallestElement(arr));
    }

    static int findSecondSmallestElement(int[] arr) {

        if(arr == null || arr.length < 2) throw new IllegalArgumentException("Must have 2 elements");

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num < smallest) {
                secondSmallest = smallest;
                smallest = num;
            } else if (num < secondSmallest && num > smallest ) {
                secondSmallest = num;
            }

            if(secondSmallest == Integer.MAX_VALUE){
                throw new IllegalArgumentException("No Distinct 2nd Smallest");
            }
        }
        return secondSmallest;
    }
}
