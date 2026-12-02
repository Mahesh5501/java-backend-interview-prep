package DSA.Practice.FrequencyPatterns;

import java.util.*;

public class FirstRepeatingCharacter {
    public static void main(String[] args) {
        String str = "programming";

        System.out.println("With HashMap (First Repeating Character) : " + findFirstRepeatingCharacterHashMap(str));
        System.out.println("With HashMap1 (First Repeating Character) : " + findFirstRepeatingCharacterHashMap1(str));
        System.out.println("With HashSet (First Repeating Character) : " + findFirstRepeatingCharacterHashSet(str));

    }

    static Character findFirstRepeatingCharacterHashMap(String str) {

        if (str == null || str.isBlank())
            return null;

        Map<Character, Integer> freqMap = new HashMap<>();

        for (char c : str.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        for (char c : str.toCharArray()) {
            if (freqMap.get(c) > 1) {
                return c;
            }
        }

        return null;
    }

    static Character findFirstRepeatingCharacterHashMap1(String str) {

        if (str == null || str.isBlank())
            return null;

        Map<Character, Integer> freqMap = new HashMap<>();

        for (char c : str.toCharArray()) {
            if (freqMap.containsKey(c))
                return c;

            freqMap.put(c, 1);
        }

        return null;
    }

    static Character findFirstRepeatingCharacterHashSet(String str) {

        if (str == null || str.isBlank()) return null;

        Set<Character> charSet = new HashSet<>();

        // for(char c : str.toCharArray()){
        // if(charSet.contains(c)) return c;
        // charSet.add(c);
        // }

        // Below is an alternative : charSet.add retuns true if no elements are there in the set.
        for (char c : str.toCharArray()) {
            if (!charSet.add(c))
                return c;
        }
        return null;
    }

}
