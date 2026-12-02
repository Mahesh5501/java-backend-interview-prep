package DSA.Practice.FrequencyPatterns;

import java.util.*;

public class FirstNonRepeatingCharactor {

    public static void main(String[] args) {
        String str = "swiss";

        System.out.println("With Brute Force : " + findFirstNonRepeatingCharactorBrute(str));
        System.out.println("With HashMap : " + findFirstNonRepeatingCharactorHashMap(str));
        System.out.println("With LinkedHashMap : " + findFirstNonRepeatingUsingLinkedHashMap(str));
        System.out.println("With Array : " + findFirstNonRepeatingCharactorArray(str));
        System.out.println("With Streams : " + findFirstNonRepeatingCharactorStreams(str));

    }

    // Using the 2 For loops (Brute Force Approach) : Takes O(n2) -> Time O(1) -> Space
    static Character findFirstNonRepeatingCharactorBrute(String str) {

        if (str == null || str.isBlank() || str.isEmpty()) {
            return null;
        }

        for (int i = 0; i < str.length(); i++) {
            int count = 0;
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }
            if (count == 1) {
                return str.charAt(i);
            }
        }

        return null;
    }

    // Using the HashMap : Takes O(n) -> Time and O(n)-> Space
    static Character findFirstNonRepeatingCharactorHashMap(String str) {

        if (str == null || str.isBlank() || str.isEmpty()) {
            return null;
        }

        Map<Character, Integer> freqMap = new HashMap<>();

        for (char c : str.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        for (char c : str.toCharArray()) {
            if (freqMap.get(c) == 1)
                return c;
        }

        return null;
    }

    // Using the LinkedHashMap : Takes O(n) -> Time and O(n)-> Space
    static Character findFirstNonRepeatingUsingLinkedHashMap(String str) {

        if (str == null || str.isBlank()) {
            return null;
        }
    
        Map<Character, Integer> freqMap = new LinkedHashMap<>();
    
        for (char c : str.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
    
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
    
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
    
        return null;
    }

    // Using the Array (only works with small cases): Takes O(n) -> Time and O(n) -> Space
    static Character findFirstNonRepeatingCharactorArray(String str) {

        if (str == null || str.isBlank() || str.isEmpty())
            return null;

        int[] charFreq = new int[26];

        // str = str.toLowerCase();

        for (char c : str.toCharArray()) {

            int index = c - 'a';
            charFreq[index]++;

        }

        for (char c : str.toCharArray()) {
            int index = c - 'a';
            if (charFreq[index] == 1)
                return c;
        }

        return null;
    }

    //Using Stream : Takes O(n2) -> Time
    static Character findFirstNonRepeatingCharactorStreams(String str) {

        if (str == null || str.isEmpty() || str.isBlank())
            return null;

        return str.chars() // Gives the IntStream of Char
                .mapToObj(c -> (char) c) // mapping back to char obj
                .filter(c -> str.indexOf(c) == str.lastIndexOf(c))
                .findFirst()
                .orElse(null);
    }
}
