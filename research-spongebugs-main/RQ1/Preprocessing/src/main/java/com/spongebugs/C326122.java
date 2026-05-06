package com.sorald;
public class C326122{
public static void main(String[] args) {
    System.out.println(indexOf("legos", "go"));
}

static int indexOf(String str, String toFind) {
    // Length of both String(s).
    int len = (str != null) ? str.length() : 0;
    int len2 = (toFind != null) ? toFind.length() : 0;

    for (int i = 0; i < len; i++) {
        int t = 0;
        while (str.charAt(i) == toFind.charAt(t) 
                && i < len && t < len2) {
            t++;
            i++;
        }
        i -= t; // <-- reset position to start of match finding position.
        if (t == len2) {
            return i; // <-- match found.
        }
    }
    // No match. Default return.
    return -1;
}

}
