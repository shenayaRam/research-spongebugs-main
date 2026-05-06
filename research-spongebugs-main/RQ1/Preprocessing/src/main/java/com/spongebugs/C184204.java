package com.sorald;
public class C184204{
 public static void main(String args[]) {
        endUp("Hleeloe");
    }

public static String endUp(String str) {
    if (str.length() < 3) {
        return str.toUpperCase();
    }
    if (str.length() >= 3) {
        String sub = str.substring(str.length() - 3, str.length());
        String front = str.substring(0, str.length() - 3);
        sub = sub.toUpperCase();
        System.out.println(front + sub);
        System.out.println(front);
        System.out.println(sub);
        System.out.println(sub.toUpperCase());
        return front + sub.toUpperCase();
    }
    return str;
}

}
