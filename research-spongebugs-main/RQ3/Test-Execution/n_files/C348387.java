package com.sorald;
public class C348387{
public static void main(String args[]){

            String temp;

            String names="Apple Banana Cabbage Daffodil";

            String[] words = names.split(" ");
            String[] reverseWords = new String[words.length];
            int counter = words.length - 1;
            for (int i = 0; i < words.length; i++) {
                reverseWords[counter] = new String(words[i]);
                counter--;
            }
            words = reverseWords;
            for(String i : words)
            {
                System.out.print(" " + i);
            }

        }

}
