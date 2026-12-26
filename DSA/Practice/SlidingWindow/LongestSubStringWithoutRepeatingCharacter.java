package DSA.Practice.SlidingWindow;

import java.util.HashSet;
import java.util.Set;

public class LongestSubStringWithoutRepeatingCharacter {
    public static void main(String[] args) {
        String str = "abcabcbb";
        System.out.println("Brute Force: " + lengthOfLongestSubstringBruteForce(str));
        System.out.println("SlidingWindow + Set: " + lengthOfLongestSubstringSlidingWindow(str));
    }

    static int lengthOfLongestSubstringBruteForce(String str) {
        int longestLen = Integer.MIN_VALUE;

        for (int i = 0; i < str.length(); i++) {
            Set<Character> charSet = new HashSet<>();

            for (int j = i; j < str.length(); j++) {
                if (charSet.contains(str.charAt(j))) {
                    break;
                }
                charSet.add(str.charAt(j));
                longestLen = Math.max(longestLen, j - i + 1);
            }
        }

        return longestLen;
    }

    static int lengthOfLongestSubstringSlidingWindow(String str) {

        int left = 0;
        int longestLen = 0;
        Set<Character> charSet = new HashSet<>();

        for (int right = 0; right < str.length(); right++) {
            if (charSet.contains(str.charAt(right))) {
                charSet.remove(str.charAt(left++));
            }

            charSet.add(str.charAt(right));
            longestLen = Math.max(longestLen, right - left + 1);
        }

        return longestLen;
    }

}
