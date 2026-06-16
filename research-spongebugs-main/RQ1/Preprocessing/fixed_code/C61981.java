package com.sorald;
public class C61981 {

    private C61981() { }  // Private constructor to hide the implicit public one

    public static boolean isValueInteger(String s) {
        try { 
            Integer.parseInt(s); 
        } catch(NumberFormatException e) { 
            return false;//For example "bhushan" 
        }
        return true; // For example "21" 
    }

}