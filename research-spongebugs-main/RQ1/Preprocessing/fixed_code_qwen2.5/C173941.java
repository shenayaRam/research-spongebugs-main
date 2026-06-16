package com.sorald;
import java.util.*;

class C173941 {
    private C173941() {}

    public static String reve(String sentence) {
        // <start issue>
        return new StringBuilder(sentence).reverse().toString();
        // <end issue>
    }
}