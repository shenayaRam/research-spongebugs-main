package com.sorald;
public class ManyMethods {

    private static String girlName;

    public static void setName(String name) {    
        girlName = name;
    }

    public static String getName() {
        return girlName;
    }

    public static void saying(String[] args){
        System.out.printf("gf was %s", getName());   
    }
}

