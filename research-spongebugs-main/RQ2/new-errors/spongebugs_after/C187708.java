package com.sorald;
public class C187708{
   public String getFirstWords(String original){
       StringBuilder firstWord = new StringBuilder("");
       String[] split = original.split(" ");

       for(String value : split){
            firstWord.append(value.substring(0,1));
        }

        return firstWord.toString();
    }

}
