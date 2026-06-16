package com.sorald;
public class C324506 {
    private char[] letterGuessedAgainst = new char[wordInPlay.length()];

    for (int i = 0; i < letterGuessedAgainst.length; i++) {
        System.out.print(letterGuessedAgainst[i]);
    }

    System.out.println("Letter guessed against is: " + letterGuessedAgainst[1]);//testing purposes
    System.out.println("My guess is: " + guess.charAt(0));//testing purposes

    for (int i = 0; i < letterGuessedAgainst.length; i++) {
        if (letterGuessedAgainst[i] == guess.charAt(0)) { //Made == since they are all Chars now
            System.out.println("Nice guess! Here are all the " + guess + "'s in the word.");
            System.out.println(hangmanScores);
            return;
        }
        else {
            System.out.println("They're not"); //returns this instead
        }
    }//end for
}