package com.sorald;
public class C239297{
// <end issue>
private int length;

public C239297(String str) {
    if (str == null || str.isEmpty()) {
        throw new IllegalArgumentException("Input string cannot be null or empty");
    }
    this.length = str.length();
}

public static int Length(String str) {
    str = str + '\0';
    int count = 0;

    for (int i = 0; str.charAt(i) != '\0'; i++) {
        count++;
    }

    return count;
}
}