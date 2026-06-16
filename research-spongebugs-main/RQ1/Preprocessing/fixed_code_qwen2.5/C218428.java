package com.sorald;

public class C218428{
    public static String removePuntuation(String s){
        char [] charArray = s.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            if(!Character.isLetter(charArray[i]) && !Character.isSpaceChar(charArray[i])){
                s = s.replace(String.valueOf(charArray[i]), "");
            }
        }
        return s;
    }

}