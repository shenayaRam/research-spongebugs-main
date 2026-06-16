package com.sorald;

public class C371180 {
    // Hide the default implementation of the method.
    private C371180() {}

    public static String addZeichenkette(String out, int i) 
    {
        if (i > 0)
        {
            out += "bla";
            i--;
            out = addZeichenkette(out, i); 

        }
        return out;
    }    

}