package com.sorald;

import java.util.regex.*;

public class C293493 {
    // <start issue>
    private static boolean checkInvalidCharacters(String identity) {
        return !identity.matches("[-\\w/.%:]+");
    }
}