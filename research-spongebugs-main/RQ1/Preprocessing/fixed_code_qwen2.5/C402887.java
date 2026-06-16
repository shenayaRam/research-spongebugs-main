package com.sorald;

public class C402887 {
    public String starOut(String str) 
    {
        String b = "";
        // Move the "*" string literal on the left side of this string comparison. (CODE_SMELL, minor)
        if(str.length() == 1 && !str.equals("*"))
        {
            b = str;
        }
        for(int i=0; i<str.length()-1;i++)
        {
             if(str.charAt(i) != '*' && str.charAt(i+1) != '*')
             {
                b = b + str.charAt(i);
             }
             if(str.charAt(i) == '*' && str.charAt(i+1) != '*')
             {
                 i = i+1;
             }
        }
        if(str.length() > 1 && str.charAt(str.length()-2) != '*' && str.charAt(str.length()-1) != '*')
        {
            b = b + str.substring(str.length()-1);
        }
        return b;
    }
}