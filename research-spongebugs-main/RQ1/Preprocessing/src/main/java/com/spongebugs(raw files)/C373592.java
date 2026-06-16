package com.sorald;
public class C373592{
public static boolean palindrome(String s) {
    if (s.charAt(0) == s.charAt(s.length() - 1)) {
        if (s.length() > 2) {
            // note the return and the corrected substring
            return palindrome(s.substring(1, s.length() - 1));
        } else
            return true;
    }
    return false;
}

}
