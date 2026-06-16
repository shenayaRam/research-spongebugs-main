package com.sorald;

import java.util.regex.*;

public class C118464 {
    // <end issue>
    private static String subStringMethod(String value, String start, String end) {
        return value.substring(value.indexOf(start), value.indexOf(end)).trim();
    }
}