package com.sorald;

public class C209224 {
    // <end issue>
    public static String concat(String... s) 
    {//Use varArgs to pass any number of arguments
        if (s != null) {
           StringBuilder sb = new StringBuilder();
           for (int i = 0; i < s.length; i++) {
              sb.append(s[i] == null ? "" : s[i]);
           }
           return sb.toString();
        } else {
            return "";
        }
    }
}