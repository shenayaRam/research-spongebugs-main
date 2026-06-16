package com.sorald;


//import java.util.Scanner; (unused import)
import java.lang.Exception;

public class ExceptionTester {
    public static void main(String[] args) {
        try {
            throw new Exception("Error Message Here");
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        };
    }    
}

