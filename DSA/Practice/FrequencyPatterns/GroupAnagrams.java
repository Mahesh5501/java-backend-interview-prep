package DSA.Practice.FrequencyPatterns;

import java.util.*;

public class GroupAnagrams {
    public static void main(String[] args) {
        String[] strArr = { "eat", "tea", "tan", "ate", "nat", "bat" };
        // String[] strArr = null;

        System.out.println("Using HashMap : " + groupAnagamsHashMap(strArr));
        System.out.println("Using FrequencyMap : " + groupAnagamsFrequencyMap(strArr)); // Use only for lower case letters

    }

    static List<List<String>> groupAnagamsHashMap(String[] strArr) {

        if(strArr == null) return new ArrayList<>();

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strArr) {

            char[] charArr = str.toCharArray();

            Arrays.sort(charArr);
            String key = new String(charArr);

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(str);
        }

        return new ArrayList<>(map.values());
    }

    static List<List<String>> groupAnagamsFrequencyMap(String[] strs) {

        if(strs == null) return new ArrayList<>();

        // Key = frequency signature
        // Value = all strings having that frequency signature
        Map<String, List<String>> map = new HashMap<>();
    
        for (String str : strs) {
    
            // 26 positions: a-z
            int[] count = new int[26];
    
            // Count every character
            for (char c : str.toCharArray()) {
                count[c - 'a']++;
            }
    
            StringBuilder keyBuilder = new StringBuilder(); // Convert frequency array into a unique String key
    
            for (int value : count) {
                keyBuilder.append('#'); // # separates one frequency from another
                keyBuilder.append(value); // Append the actual frequency
            }
    
            String key = keyBuilder.toString();
    
            map.putIfAbsent(key, new ArrayList<>()); // If this frequency pattern doesn't exist, create an empty list.
            map.get(key).add(str); // Add the original string to its group.
        }
    
        return new ArrayList<>(map.values()); // Return all groups.
    }

}
