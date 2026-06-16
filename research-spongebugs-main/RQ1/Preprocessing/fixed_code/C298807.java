package com.sorald;

public class C298807 {
    // <end issue>

        // Your implementation here
    }

    public static String Esc(int n, int m) {
       String s = new String(new char[m]).replace("\0", ".");
       return n == m+1 ? s+(m+1) : s+(m+1)+"\n"+ Esc(n,m+1) +"\n"+s+(m+1);
    }
}