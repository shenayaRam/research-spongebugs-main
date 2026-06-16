package com.sorald;

public class C220064 {
    // <end issue>
    public static int compare(String a, String b, int pos) {
        if (a.charAt(pos) == b.charAt(pos) && pos >= a.length() && pos >= b.length()) 
            return 0;
        else if (a.charAt(pos) > b.charAt(pos)) 
            return 1;
        else if (a.charAt(pos) < b.charAt(pos)) 
            return -1;
        else {
            pos++;
            if (pos < a.length() && pos < b.length())
                return compare(a, b, pos);
            else if (pos < a.length() && pos >= b.length())
                return 1;
            else if (pos >= a.length() && pos < b.length())
                return -1;
            else
                return 0;
        }
    }
}