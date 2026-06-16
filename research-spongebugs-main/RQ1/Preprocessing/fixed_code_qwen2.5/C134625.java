package com.sorald;

public class C134625 {
    public static void main(String...a) {
        String[] s = {"a", "b", "c", "-", "g", "t", "-", "q", "-", "a", "s", "d", "-", "a", "b", "y"};
        
        String[] sdf = new String[100];
        int sop = 0;
        
        for (int kk = 0; kk < s.length; kk++) {
            if (!s[kk].equals("-")) {
                sdf[sop] = s[kk];
                sop++;
            }
        }
    }
}