package DSA.Practice.SlidingWindow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAllAnagramsInAString {
    public static void main(String[] args) {
        String p = "cbaebabacd";
        String s = "abc";

        System.out.println("Brute:  " + findAnagramsBruteForce(s, p));
        System.out.println("Window: " + findAnagramsSlidingWindow(s, p));
    }

    static List<Integer> findAnagramsBruteForce(String s1, String s2) {
        List<Integer> ans = new ArrayList<>();
        if (s1.length() > s2.length())
            return ans;

        char[] arr1 = s1.toCharArray();
        Arrays.sort(arr1);

        int k = s1.length();

        for (int start = 0; start < s2.length() - k; start++) {
            char[] window = s2.substring(start, start + k).toCharArray();
            Arrays.sort(window);
            if (Arrays.equals(arr1, window)) {
                ans.add(start);
            }
        }

        return ans;
    }

    static List<Integer> findAnagramsSlidingWindow(String s1, String s2) {
        List<Integer> ans = new ArrayList<>();

        if (s1.length() > s2.length())
            return ans;

        char[] charArr1 = new char[26];
        char[] charArr2 = new char[26];

        for (int i = 0; i < s1.length(); i++) {
            charArr1[s1.charAt(i) - 'a']++;
        }

        int k = s1.length();
        int left = 0;

        for (int right = 0; right < s2.length(); right++) {
            charArr2[s2.charAt(right) - 'a']++;

            if (right - left + 1 > k) {
                charArr2[s2.charAt(left) - 'a']--;
                left++;
            }

            if (right - left + 1 == k) {
                if (Arrays.equals(charArr1, charArr2)) {
                    ans.add(left);
                }
            }
        }

        return ans;
    }
}
