package com.sorald;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class C152560 {
    private C152560() {
        System.out.println("No instances allowed.");
    }

    public static void drawNumbers() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        for (Integer number : numbers) {
            System.out.print(number + "" + number);
        }
    }

    public static void main(String[] args) {
        drawNumbers();
    }
}