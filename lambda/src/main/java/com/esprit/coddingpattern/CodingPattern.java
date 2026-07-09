package com.esprit.coddingpattern;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CodingPattern {
    public static void main(String [] args) {

        // Active Employees name
        List<Employee> employees = List.of(new Employee("test", 10.0), new Employee("test", 10.0), new Employee("a test", 12.0));
        List<String> names = employees.stream()
                .filter(employee -> Objects.nonNull(employee) && Objects.nonNull(employee.name()))
                .map(Employee::name)
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(names);

        // Pattern : group by + count
        Map<String, List<Employee>> map = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::name
                ));
        Map<String, List<String>> map2 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::name,
                        Collectors.mapping(Employee::name, Collectors.toList())
                ));


        Map<String, Long> collect = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::name,
                        Collectors.counting()
                ));

        Map<String, Long> collect2 = Stream.of("test", "test", "a test")
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(map);
        System.out.println(map2);
        System.out.println(collect);
        System.out.println(collect2);
    }
}
