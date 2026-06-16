package com.sorald;
public class Hooks
{
    private Hooks() {
        // Private constructor to hide the implicit public one.
    }
    
    public static void programHook() {
       System.out.println("print");
    }
}