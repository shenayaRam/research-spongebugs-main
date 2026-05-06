package com.sorald;
public class C76889{
String increment(String s) {
    char[] a = s.toCharArray();
    boolean incremented = false;
    for (int i = a.length - 1; i >= 0 && !incremented; i--) {
        if (Character.isDigit(a[i])) {
            if (a[i] == '9') {
                a[i] = '0';
            } else {
                a[i] = (char) (a[i] + 1);
                incremented = true;
            }
        }
    }
    if (!incremented) {
        throw new IllegalArgumentException("Failed to increment " + s);
    }
    return new String(a);
}

}
