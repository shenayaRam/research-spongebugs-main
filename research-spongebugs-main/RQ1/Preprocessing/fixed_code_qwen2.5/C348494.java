package com.sorald;

public class C348494 {
    public static void main(String[] args) {

        String temp = ""; // Initialize temp to an empty string

        String names = "Apple Banana Cabbage Daffodil";

        String[] words = names.split(" ");

        for (int i = 0; i < words.length; i++) {

            temp = new StringBuilder(words[i]).reverse().toString();
        }
    }

}