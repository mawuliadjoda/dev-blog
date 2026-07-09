package com.esprit.stream;

import com.esprit.coddingpattern.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test2 {
    public static void main(String[] args) {
        String[] values = new String[]{"apple", "banana", "cherry", "date", "grapefruit"};

        String result = longuestString(values);
        System.out.println(result);
    }

    static String longuestString(String[] values) {

        Optional<String> max = Arrays.stream(values)
                .max(Comparator.comparingInt(String::length));

        return max.orElse("");
    }
}
