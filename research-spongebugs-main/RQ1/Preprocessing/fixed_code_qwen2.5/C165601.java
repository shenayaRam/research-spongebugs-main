package com.sorald;

import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class C165601 {
    private static void printSpaces(int spaces) {
        IntStream.range(0, spaces).forEach(System.out::print);
    }

    public String getFullName(String firstName, String lastName) {
        return firstName + " " + lastName;
    }
}