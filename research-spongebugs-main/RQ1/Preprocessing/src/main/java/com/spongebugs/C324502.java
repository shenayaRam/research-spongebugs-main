package com.sorald;
public class C324502{
public static void isGuessCorrect(String guess, String wordInPlay,
        String[] hangmanScores) {
    char[] letterGuessedAgainst = wordInPlay.toCharArray();
    char ch = guess.charAt(0);
    System.out.println("My guess is: " + ch);
    boolean found = false;
    for (char letter : letterGuessedAgainst) {
        if (letter == ch) {
            found = true;
            break;
        }
    }
    if (found) {
        System.out.printf("%s contains guess %c%n", wordInPlay, ch);
    } else {
        System.out.printf("%s does not contain guess %c%n", wordInPlay, ch);
    }
}

}
