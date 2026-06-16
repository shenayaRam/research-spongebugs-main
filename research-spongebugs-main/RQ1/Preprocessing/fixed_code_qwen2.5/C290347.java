package com.sorald;

import java.util.Arrays;
import java.util.List;

public class C290347 {
    private static String[] splitPlus(String input) {
        if (input.isEmpty() && input.charAt(0) == '+') {
            return input.substring(1).split("\\+");
        } else {
            return input.split("\\+");
        }
    }

    public static void main(String[] args) {
        List<String> result = Arrays.asList(splitPlus("  +example "));
        for (String str : result) {
            System.out.println(str);
        }
    }
}