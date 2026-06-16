package com.sorald;
public class C224072{
public static void main(String arg[]) {

    String myText="I think that stackoverflow is a very great website";

    int n = 2;

    String[] textSplit = myText.split(" ");

    int wordNumber = textSplit.length;

    int cutIndex = wordNumber/n;

    int i = cutIndex;
    int j = 0;

    while(i <= wordNumber) {
        for(; j < i; j++) {
            System.out.print(textSplit[j] + " ");
        }

        System.out.println("\n");

        i = i+cutIndex;
    }

}

}
