package com.esprit.stream;

import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {



    public static void main(String[] args) {
        String[] values = new String[]{"aaa", "10", "bbb", "50", "ccc", "30" , "20", "ddd", "40", "10"};
        List<Integer> results = filterNumeric(values);
        System.out.println(results);

        List<?> list = Stream.of(values)
                .map(s -> {
                    try {
                        return Optional.of(Integer.parseInt(s));
                    } catch (NumberFormatException e) {
                        return Optional.empty();
                    }
                })
                .flatMap(Optional::stream)
                .sorted()
                .distinct()
                .toList();
        System.out.println(list);

        String collected = Stream.of("a", "b", "c")
                .collect(Collectors.joining(","));
        System.out.println(collected);
    }

   static List<Integer> filterNumeric(String[] values) {
       return Stream.of(values)
               .map(Test::convert)
               .flatMap(Optional::stream)
               .distinct()
               .sorted(Integer::compareTo)
               .toList();
   }

    private static Optional<Integer> convert(String s) {
        try {
            return Optional.of(Integer.parseInt(s));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
