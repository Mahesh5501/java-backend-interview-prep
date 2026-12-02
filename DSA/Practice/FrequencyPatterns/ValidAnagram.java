package DSA.Practice.FrequencyPatterns;

import java.util.*;

public class ValidAnagram {
    public static void main(String[] args) {
        String t1 = "listen", t2 = "silent";
        System.out.println("(With Sorting) : Valid Anagram ? :  " + validAnagramWithSorting(t1, t2));
        System.out.println("(With HashMap) : Valid Anagram ? :  " + validAnagramWithHashMap(t1, t2));

    }

    static boolean validAnagramWithSorting(String str1, String str2) {

        if (str1 == null || str2 == null || str1.length() != str2.length())
            return false;

        char[] charArr1 = str1.toCharArray();
        char[] charArr2 = str2.toCharArray();

        Arrays.sort(charArr1);
        Arrays.sort(charArr2);

        return Arrays.equals(charArr1, charArr2);
    }

    static boolean validAnagramWithHashMap(String str1, String str2) {

        if (str1 == null || str2 == null || str1.length() != str2.length())
            return false;

        Map<Character, Integer> charFreqMap = new HashMap<>();

        for (char c : str1.toCharArray()) {
            charFreqMap.put(c, charFreqMap.getOrDefault(c, 0) + 1);
        }

        for (char c : str2.toCharArray()) {

            if (!charFreqMap.containsKey(c)) {
                return false;
            }

            charFreqMap.put(c, charFreqMap.get(c) - 1);
            if (charFreqMap.get(c) == 0) {
                charFreqMap.remove(c);
            }
        }

        return charFreqMap.isEmpty();
    }

}
