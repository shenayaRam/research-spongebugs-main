package com.sorald;
public class C290347{
public static String[] splitPlus(String input) {
    String toSplit = (!input.isEmpty() && input.charAt(0) == '+') ? input.substring(1) : input;
    return toSplit.split("\\+");
}

}
