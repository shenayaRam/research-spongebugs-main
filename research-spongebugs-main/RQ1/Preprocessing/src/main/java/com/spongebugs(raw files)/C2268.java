package com.sorald;
public class C2268{
 public static float ratioNumbers(final String input) {
    return input.chars().filter(c -> Character.isDigit(c)).count()/(float)input.length();
 }

}
