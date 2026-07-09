package com.esprit.leetcode;

import javax.swing.text.html.Option;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstRepeatedCaracter {
    public static void main(String[] args) {
        System.out.println( findFistRepeated("swiss"));
        System.out.println(findFistRepeated_("swiss").orElseThrow());
        System.out.println(findFistRepeated__("swiss").orElseThrow());
        System.out.println(firstRepeated("swiss").orElseThrow());
        System.out.println(firstNonRepeated("swiss").orElseThrow());
    }

    // Without Java 8
    public static Character findFistRepeated(String s) {

        for (char c : s.toCharArray()) {
            if (s.indexOf(c) != s.lastIndexOf(c)) {
                return c;
            }
        }
        return null;
    }

    public static Optional<Character> findFistRepeated_(String s) {

        LinkedHashMap<Integer, Long> map = s.chars()
                .boxed()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                ));


       return map.entrySet()
                .stream()
                .filter(c-> c.getValue() > 0)
                .map(c-> (char) c.getKey().intValue())
                .findFirst();
    }

    public static Optional<Character> findFistRepeated__(String s) {

        Set<Integer> seen = new HashSet<>();

        return s.chars()
                .filter(c -> !seen.add(c))
                .mapToObj(c-> (char) c)
                .findFirst();
    }

    public static Optional<Character> firstRepeated(String s) {
        Set<Integer> seen = new HashSet<>();

        return s.chars()
                .filter(seen::add)
                .mapToObj(c-> (char) c)
                .findFirst();
    }

    public static Optional<Character> firstNonRepeated(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                return Optional.of(entry.getKey());
            }
        }
        return Optional.empty();

    }

}
