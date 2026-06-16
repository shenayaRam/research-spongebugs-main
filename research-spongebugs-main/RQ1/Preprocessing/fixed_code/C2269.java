package com.sorald;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class C2269 {
    private C2269() {}

    public static float ratioNumbers(final String input) {
        return input.replaceAll("[^\\d.]", "").length() * 1.0f / input.length();
        // <end issue>
    }
}