package com.sorald;
public class C395922{
{
        String sentence="This is String";
        String[] words=sentence.split(" ");
        String inverted=" ";
        for(String eachWord : words){           
            for(int i=0;i<eachWord.length();i++){
                inverted+=eachWord.charAt(eachWord.length()-1-i);
            }
            inverted+=" ";
}
        System.out.println("Inverted words in the given sentence is :"+inverted);
    }

}
