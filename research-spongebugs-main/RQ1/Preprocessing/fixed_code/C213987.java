package com.sorald;

import java.util.HashMap;
import java.util.Map;

public class C213987 {
    private static final Map<Integer, Boolean> statusMap = new HashMap<>();

    public static boolean checkStatus(Integer a) {
        return statusMap.containsKey(a);
    }

    private C213987() {}

    // Output must be clean Java code that compiles.
}