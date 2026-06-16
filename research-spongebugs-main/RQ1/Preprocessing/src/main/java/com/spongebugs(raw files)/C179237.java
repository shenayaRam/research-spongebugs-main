package com.sorald;
public class C179237{
public static boolean compareLastFourCharacters(String first, String second) {
    try {
        first = first.substring(first.length() - 4);
        return second.endsWith(first);
    } catch (IndexOutOfBoundsException exception) {
        return false;
    }
}

}
