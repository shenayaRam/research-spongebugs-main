package com.sorald;
private C383266(String in, char padChar, int length) {
    if (length == 0 || length < in.length()) {
        throw new IllegalArgumentException("Length cannot be zero or less than input string length");
    }
    sb = new StringBuilder(length);
    sb.append(in);
}

public static String padString(String in, char padChar, int length) {
    StringBuilder sb = new StringBuilder(length);
    sb.append(in);
    for (int i = in.length(); i < length; i++) {
        sb.insert(0, padChar);
    }
    return sb.toString();
}