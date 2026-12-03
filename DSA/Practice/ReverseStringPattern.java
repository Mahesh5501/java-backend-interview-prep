package DSA.Practice;

import java.util.ArrayDeque;
import java.util.Deque;

public class ReverseStringPattern {
    public static void main(String[] args) {

        String str = "HelloWorld";
        System.out.println("Using the StringBuilder : " + reverseUsingStringBuilder(str));
        System.out.println("Using the Two Pointers : " + reverseUsingTwoPointer(str));
        System.out.println("Using the Stack DS : " + reverseUsingStack(str));

    }

    static String reverseUsingStringBuilder(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    static String reverseUsingTwoPointer(String str) {

        int left = 0;
        int right = str.length() - 1;

        char[] charArr = str.toCharArray();

        while (left < right) {
            char temp = charArr[left];
            charArr[left] = charArr[right];
            charArr[right] = temp;

            left++;
            right--;
        }

        return new String(charArr);
    }

    static String reverseUsingStack(String str) {

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());

        }

        return sb.toString();
    }

}
