package com.sorald;
public class C399391{
public static String toPigLatin(String x) {
    if (x == null) return null;
    String[] a = x.toLowerCase().split(" ");
    String b = "";
    int i = 0;
    while (i < a.length) {
        b = "bcdfghjklmnpqrstvwxz".contains("" + a[i].charAt(0))
                ? String.valueOf(b) + a[i].substring(1, a[i].length()) + a[i].charAt(0) + "ay"
                : String.valueOf(b) + a[i] + "yay";
        if (i != a.length - 1)
            b = String.valueOf(b) + " ";
        ++i;
    }
    return b;
}

}
