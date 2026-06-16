package com.sorald;
 import java.util.*;

class LongestWord2 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        String longestWord = "";
        String temp = "";
        int longestWordLength = 0;
        int numOfWords = 10; // num of words to ask from user
            System.out.println("Please enter " + numOfWords + " words");
        for (int i = 0; i<numOfWords ; i++) { // loop for taking words as input
            temp = userInput.next();
            if(temp.length() > longestWordLength){
                longestWordLength = temp.length();
                longestWord = temp;
            }
        }
        System.out.println("Longest Word = " + longestWord);
        System.out.println("Longest Word Length = " + longestWordLength);
        userInput.close();
    }
}

