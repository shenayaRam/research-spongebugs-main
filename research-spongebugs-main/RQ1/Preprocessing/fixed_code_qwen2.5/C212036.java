package com.sorald;

public class C212036 {
    private int stringToInt(String text) // could be public static in a util class
    {
        if(text == null || text.trim().equals("")) // <end issue>
            return 0;
        
        else
        {
            return Integer.parseInt(text);
        }
    }
}