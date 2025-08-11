package com.capgemini.migrationtest;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<String> names = Stream.of("Alice", "Bob", "Charlie")
                                   .collect(Collectors.toList());
        names.forEach(System.out::println);

        System.out.println("Sum of 2 and 3 is: " + add(2, 3));
    }

    public static int add(int a, int b) {
        return a + b;
    }
}