package com.esprit.codingchallenge;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountFrequencyOfCharacter {
    static void main(String[] args) {
        // Map<Character, Long> input = countFrequencyJava8("aabbcddd");
        Map<Character, Long> input = countFrequency("aabbcddd");
        System.out.println(input);
    }

    static Map<Character, Long> countFrequencyJava8(String input) {


        return input.chars()
                .mapToObj(value -> (char) value)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));
    }

    static Map<Character, Long> countFrequency(String input) {
        Map<Character, Long> map = new HashMap<>();
        char[] array = input.toCharArray();
        for (char c : array) {
            map.put(c, map.getOrDefault(c, 0L) + 1);
        }
        return map;
    }
}
