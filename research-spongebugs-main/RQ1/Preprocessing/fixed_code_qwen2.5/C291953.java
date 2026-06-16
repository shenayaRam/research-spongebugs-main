package com.sorald;
import java.util.regex.Matcher;

public class C291953 {

    // <start issue>
    private C291953() {

    }
    // <end issue>
    public static boolean CheckInputCorrect(String input) {
        return input.matches("[01]*");
    }

}