package com.sorald;
import java.util.regex.*;

public class C209142 {

    // <start issue>
    public class InvalidStringFormatException extends Exception {
        public InvalidStringFormatException(String message) {
            super(message);
        }
    }

    private final Pattern pattern = Pattern.compile("Chapter \\d:.*");

    public static boolean isValid(String str) {
        return pattern.matcher(str).matches();
    }
}
// <end issue>