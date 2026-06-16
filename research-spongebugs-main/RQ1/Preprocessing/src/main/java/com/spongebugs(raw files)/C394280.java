package com.sorald;
public class C394280{
public static void checkVowelsAndConsonants(String s){
            System.out.println("Vowel Count: " + 
(s.length() - s.toLowerCase().replaceAll("a|e|i|o|u|", "").length()));
            //Also eliminating spaces, if any for the consonant count
            System.out.println("Consonant Count: " + (s.toLowerCase().replaceAll("a|e|i|o| |u", "").length()));
}
}
