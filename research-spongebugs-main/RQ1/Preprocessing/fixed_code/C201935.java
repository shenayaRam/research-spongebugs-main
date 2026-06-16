package com.sorald;

public class C201935 {
    private int num;

    // <end issue>
    public static boolean isPrime(int p){
        for(int y = 2 ; y < p ; y++){
            if(p % y == 0){
                return false; 
            }
        }
        return true;
    }

}