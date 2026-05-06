package com.sorald;
public class C245140{
public static String group(String in) {
    // Get the length of the first group
    int i = (in.length() - 1) % 3 + 1;

    // Add the first group
    StringBuilder out = new StringBuilder(in.substring(0, i));

    // Add the other groups, each prefixed with a space
    for (int k = i; k < in.length(); k += 3){
        out.append(" " + in.substring(k, k + 3));
    }

    return out.toString();
}

}
