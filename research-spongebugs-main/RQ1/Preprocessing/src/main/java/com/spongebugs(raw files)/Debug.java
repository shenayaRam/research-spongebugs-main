package com.sorald;
public class Debug {
    public static boolean debug = true;
    public static int debLev = 5;

    public static void print(String stringa){
        if(debug)
            System.out.println(stringa);
    }

    public static void print(String stringa, int level){
        if(debug && level >= debLev){
            System.out.println(stringa);
        }
    }
}

