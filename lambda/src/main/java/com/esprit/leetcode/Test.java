package com.esprit.leetcode;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        // System.out.println(firstNonRepeatingChar("geeksforgeeks"));
        List<String> strings = List.of("test1", "test2", "test3");
        String collectedStrings = strings.stream().collect(Collectors.joining(","));
        System.out.println(collectedStrings );

        String collected = String.join(",", strings);
        System.out.println(collected);

        StringJoiner joiner = new StringJoiner(",");
        joiner.add("test1").add("test2").add("test3");
        System.out.println(joiner);
    }


    // Input: s = "geeksforgeeks"
    // Output: 'f'
    static char firstNonRepeatingChar(String s) {

        Map<Character, Integer> frequencyMap = new HashMap<>();

        for (char c : s.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }


        return s.charAt(0);
    }
}
