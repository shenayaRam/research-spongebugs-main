package com.sorald;


import java.io.BufferedReader;  
import java.io.IOException;  
import java.io.InputStreamReader;  

public class RemoveVowels {  
    public static void main(String []args) {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));  

        try { 
            System.out.println("Sample Program to Remove Vowels");  
            System.out.println("from a given string \n");  
            System.out.println("Enter a words : ");  
            String s = in.readLine();      
            System.out.println("\n" + "String with Vowels removed : ");  
            String r = removeVowels(s);  
            System.out.println(r);  
        }
        catch (IOException ed){} 
    }

    private static String removeVowels(String s) {  
        String finalString = "";  
        for (int i = 0;i < s.length(); i++) {      
            if (!isVowel(Character.toLowerCase(s.charAt(i)))) {  
                finalString = finalString + s.charAt(i);  
            }  
        }  
        return finalString;  
    }

    private static boolean isVowel(char c) {  
        String vowels = "aeiou";   
        for (int i=0; i<5; i++) {   
            if (c == vowels.charAt(i))  
                return true;  
        }  
        return false;     
    }  
}

