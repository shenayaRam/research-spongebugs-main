package com.sorald;
public class C1566 {
    // <end issue>

    public static boolean kPalindrome(String s, int k) {
        if (s.length() <= 1) {
            return true;
        }
        char[] c = s.toCharArray();
        if (c[0] != c[c.length - 1]) {
            if (k <= 0) {
                return false;
            } else {
                char[] minusFirst = new char[c.length - 1];
                System.arraycopy(c, 1, minusFirst, 0, c.length - 1);
                char[] minusLast = new char[c.length - 1];
                System.arraycopy(c, 0, minusLast, 0, c.length - 1);
                return kPalindrome(String.valueOf(minusFirst), k - 1)
                   || kPalindrome(String.valueOf(minusLast), k - 1);
            }
        } else {
            char[] minusFirstLast = new char[c.length - 2];
            System.arraycopy(c, 1, minusFirstLast, 0, c.length - 2);
            return kPalindrome(String.valueOf(minusFirstLast), k);
        }
    }
}