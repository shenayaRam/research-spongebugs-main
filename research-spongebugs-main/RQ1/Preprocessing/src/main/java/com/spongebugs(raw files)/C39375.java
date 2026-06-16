package com.sorald;
public class C39375{
public static int indexOf(String haystack, String needle, int ordinal) {
    try {
        return haystack.length() - haystack.split(needle, ordinal + 1)[ordinal].length() - 1;
    } catch (ArrayIndexOutOfBoundsException e) {
        return -1;
    }
}

}
