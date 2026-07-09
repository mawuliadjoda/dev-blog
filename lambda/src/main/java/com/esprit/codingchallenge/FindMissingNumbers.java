package com.esprit.codingchallenge;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FindMissingNumbers {
    public static void main() {
        int[] arr = new int[]{1, 2, 1, 2, 5, 8};
        Set<Integer> missings = findMissing(arr);
        System.out.println(missings);
    }

    public static Set<Integer> findMissing(int[] input) {
        int min = Arrays.stream(input).min().getAsInt();
        int max = Arrays.stream(input).max().getAsInt();

        Set<Integer> existing = Arrays.stream(input)
                .boxed()
                .collect(Collectors.toSet());

        return IntStream.rangeClosed(min, max)
                .filter(value -> !existing.contains(value))
                .boxed()
                .collect(Collectors.toSet());

    }


}
