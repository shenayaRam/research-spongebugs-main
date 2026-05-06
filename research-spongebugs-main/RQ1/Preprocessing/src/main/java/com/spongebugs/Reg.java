package com.sorald;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Reg {
    public static void main(String[] args) {
    Pattern pattern = Pattern.compile("[a-zA-Z]+(/[a-zA-Z]+)+");
    Matcher matcher = pattern.matcher("a/b/c");
    System.out.println(matcher.matches());
    }
}

