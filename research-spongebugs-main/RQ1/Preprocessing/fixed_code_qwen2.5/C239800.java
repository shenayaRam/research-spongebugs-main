package com.sorald;

public class C239800 {
    // <end issue>
    public static int keywordCount(String str, String substr) {
        int count = 0;
        int i = 0;
        while ((i=str.indexOf(substr, i)) != -1) {
            count++;
            i += substr.length();
        }
        System.out.println(count);
        return count;
    }
}