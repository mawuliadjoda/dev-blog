package com.esprit.capitalone;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
    private static Optional<Integer> convert(String s) {
        try {
            return Optional.of(Integer.parseInt(s));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    static void main(String[] args) {

        String[] input = new String[]{"aaa", "20", "30", "bb", "40", "60", "ccc", "10", "50"};

        List<Integer> result = Arrays.asList(input).stream()
                .map(Main::convert)
                .flatMap(Optional::stream)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
