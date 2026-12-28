package DSA.Practice.SlidingWindow;

import java.util.Arrays;

public class PermutationInString {
    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";

        System.out.println("Brute Force:  " + checkPermutationInStringBruteForce(s1, s2));
        System.out.println("Sliding Window: " + checkPermutationInStringSlidingWindow(s1, s2));
    }

    static boolean checkPermutationInStringBruteForce(String s1, String s2) {
        if (s1.length() > s2.length())
            return false;

        char[] s1CharArr = s1.toCharArray();
        Arrays.sort(s1CharArr);
        int k = s1.length();

        for (int i = 0; i < s2.length() - k; i++) {
            char[] window = s2.substring(i, i + k).toCharArray();
            Arrays.sort(window);

            if (Arrays.equals(s1CharArr, window)) {
                return true;
            }
        }

        return false;
    }

    static boolean checkPermutationInStringSlidingWindow(String s1, String s2) {

        if (s1.length() > s2.length())
            return false;

        char[] need = new char[26];
        char[] window = new char[26];

        for (int i = 0; i < s1.length(); i++) {
            need[s1.charAt(i) - 'a']++;
        }

        int k = s1.length();
        int left = 0;

        for (int right = 0; right < s2.length(); right++) {
            window[s2.charAt(right) - 'a']++;

            if (right - left + 1 > k) {
                window[s2.charAt(left) - 'a']--;
                left++;
            }

            if (right - left + 1 == k) {
                if (Arrays.equals(need, window)) {
                    return true;
                }
            }
        }

        return false;
    }
}
