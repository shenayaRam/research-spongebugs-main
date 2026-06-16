package com.sorald;
public class C383392{
   public void countWordsLetters(String s){
        String str[]=s.split(" ");
        System.out.println("No. of words in string::"+str.length);
        for (int i=0;i<str.length;i++){
            System.out.println("No of letters in "+i+" word "+str[i].length());
        }
    }

}
