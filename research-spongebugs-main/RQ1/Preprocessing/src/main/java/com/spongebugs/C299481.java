package com.sorald;
public class C299481{
public static void main(String[] args) {
    String s = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ - Ã¥Ã¦Ã¸Ã…Ã†Ã˜";
    String yourstr = "Ã˜123456";
    System.out.println(myfunc(s, yourstr));
}
private static boolean myfunc(String s, String yourstr) {
    for (int i = 0; i < yourstr.length(); i++) {
        char c = yourstr.charAt(i);  
        if (s.indexOf(c) > 0) {
            return true;
        }
    }
    return false;
}

}
