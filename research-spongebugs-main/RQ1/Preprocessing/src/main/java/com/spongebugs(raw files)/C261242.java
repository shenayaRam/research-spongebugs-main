package com.sorald;
public class C261242{
public static String[] splitRaw(String input, String separator) {
    String regex = java.util.regex.Pattern.quote(separator);
    return input.split(regex);
}

}
