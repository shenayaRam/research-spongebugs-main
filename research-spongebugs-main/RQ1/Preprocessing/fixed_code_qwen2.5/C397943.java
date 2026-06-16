package com.sorald;
public class C397943{

    private C397943() {
        throw new IllegalArgumentException();
    }

    public static String LcpFinder(String s1 , String s2){
        if (s1 == null || s2 == null){
            throw new IllegalArgumentException();
        }

        int minLength = 0;

        if (s1.length() < s2.length()){
            minLength = s1.length();
        }
        else{
            minLength = s2.length();
        }

        for (int i = 0 ; i < minLength ; i++){
            if(s1.charAt(i) == s2.charAt(i)){
                continue;
            }
            else{
                return s1.substring(0,i);
            }           
        }
        return s1.substring(0,minLength); 
    }

}