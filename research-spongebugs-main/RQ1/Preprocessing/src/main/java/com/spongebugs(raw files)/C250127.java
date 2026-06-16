package com.sorald;
public class C250127{
public boolean isPalindrome(String s) {
    s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    int b = 0;
    int e = s.length()-1;

    while(b < e) {
        if(s.charAt(b++) != s.charAt(e--))
            return false;
    }
    return true;
}

}
