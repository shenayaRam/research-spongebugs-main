package com.sorald;

public class C171301 {
    // <start issue>
    private static int a;
    // <end issue>

    static {
        String x = System.getProperty("abc");
        try {  
           a = Integer.parseInt(x);
        }
        catch (Exception e){
            throw new IllegalArgumentException
               ("missing or invalid system property 'abc': "+x);
        }
    }

}