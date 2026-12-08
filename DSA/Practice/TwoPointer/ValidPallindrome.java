package DSA.Practice.TwoPointer;

public class ValidPallindrome {
    public static void main(String[] args) {
        String str = "madam";

        System.out.println("Using Brute Force With String Builder : " + isValidPallindromeBrute(str));
        System.out.println("Using Brute Force With Two Pointer : " + isValidPallindromTwoPointer(str));
        System.out.println("Using Brute Force With Two Pointer (Optimal) : " + isValidPallindromTwoPointerOptimal(str));

    }

    static boolean isValidPallindromeBrute(String str) {

        StringBuilder sb = new StringBuilder(str);
        sb.reverse();
        return str.equals(sb.toString());
    }

    static boolean isValidPallindromTwoPointer(String str) {

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    static boolean isValidPallindromTwoPointerOptimal(String str) {

        int left = 0;
        int right = str.length() - 1;

        while (left < right) {

            while (left < right && !Character.isLetterOrDigit(str.charAt(left))) {
                left++;
            }

            while (left < right && !Character.isLetterOrDigit(str.charAt(left))) {
                right--;
            }

            char leftChar = Character.toLowerCase(str.charAt(left));
            char rightChar = Character.toLowerCase(str.charAt(right));

            if (leftChar != rightChar) {
                return false;
            }

            left++;
            right--;

        }

        return true;
    }

}
