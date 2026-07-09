package com.esprit.codingchallenge;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FindDuplicateInArray {
    static void main(String[] args) {
        // Integer[] duplicate = findDuplicateUsingJava8(new Integer[]{1, 1, 2, 3, 4, 2});
        Integer[] duplicate = findDuplicate(new Integer[]{1, 1, 2, 3, 4, 2});

        System.out.println(Arrays.toString(duplicate));
    }

    static Integer[] findDuplicateUsingJava8(Integer[] inputs) {
        Map<Integer, Long> map = Stream.of(inputs)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));
        List<Integer> duplicated = new ArrayList<>();
        map.forEach((key, value) -> {
            if (value > 1) {
                duplicated.add(key);
            }
        });
        System.out.println(duplicated);
        return duplicated.toArray(Integer[]::new);
    }
    static Integer[] findDuplicate(Integer[] inputs) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicate = new HashSet<>();
        for (Integer input : inputs) {
            if (!seen.add(input)) {
                duplicate.add(input);
            }
        }
        return duplicate.toArray(Integer[]::new);

    }
}
