package com.sorald;
public class C2269{
public static float ratioNumbers(final String input) {
    return input.replaceAll("[^\\d.]", "").length()* 1.0f/input.length();
}

}
