package com.sorald;
public class Cls {

    private static int count = 0;
    private int id;

    public Cls() { 
        id = count;
        count++;
    }
}

