package com.sorald;

import java.util.Arrays;
import java.util.List;

public class C244252 {
    public static void main(String[] args) {
        String s1 = new String("Random words in a sentence");
        // <end issue>

        // Split the string into words
        List<String> words = Arrays.asList(s1.split(" "));
    }
}