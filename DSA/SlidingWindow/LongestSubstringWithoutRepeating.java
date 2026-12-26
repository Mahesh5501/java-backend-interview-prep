package DSA.SlidingWindow;

import java.util.HashSet;
import java.util.Set;

/*
Problem: Longest Substring Without Repeating Characters (LeetCode 3)

Return the length of the longest substring with all distinct characters.
Examples: s = "abcabcbb" → 3

See notes/Problem_04_Longest_Substring_Without_Repeating.md — every approach below matches the note.
*/

public class LongestSubstringWithoutRepeating {

    public static void main(String[] args) {
        String str = "abcabcbb";
        System.out.println("Brute Force: " + lengthOfLongestSubstringBruteForce(str));
        System.out.println("SlidingWindow + Set: " + lengthOfLongestSubstringSlidingWindow(str));
    }

    // APPROACH 1: BRUTE FORCE (every substring from each start)
    // Why: baseline — break inner loop on first duplicate.
    // Time: O(n^2) Extra space: O(min(n, Σ))
    public static int lengthOfLongestSubstringBruteForce(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int best = 0;

        for (int start = 0; start < s.length(); start++) {

            Set<Character> seen = new HashSet<>();

            for (int end = start; end < s.length(); end++) {
                char c = s.charAt(end);
                if (seen.contains(c)) {
                    break;
                }
                seen.add(c);
                best = Math.max(best, end - start + 1);
            }
        }
        return best;
    }

    // APPROACH 2: SLIDING WINDOW + HASHSET (OPTIMAL — DEFAULT INTERVIEW)
    // Why: shrink left until duplicate is gone; each char enters/leaves once.
    // Time: O(n) Extra space: O(min(n, alphabet))
    public static int lengthOfLongestSubstringSlidingWindow(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int left = 0;
        int best = 0;
        Set<Character> charSet = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);

            while (charSet.contains(currentChar)) {
                charSet.remove(s.charAt(left));
                left++;
            }

            charSet.add(currentChar);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

}