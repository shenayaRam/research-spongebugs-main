package com.sorald;
public class C298004{
public static boolean doesMatch(String str1, String str2) {
    if (str1.length() == str2.length()) {
        for (int i = 0; i < str1.length(); i++) {
            char ch = str1.charAt(i);
            // check the character if not x then compare
            if (ch != 'x' && ch != str2.charAt(i)) {
                return false;
            }
        }
    }
    return true;
}

}
