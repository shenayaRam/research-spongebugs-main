package com.sorald;
public class C314889{
public static void printChars(char ch1, char ch2, int numberPerLine) {

    for (char i = ch1; i <= ch2/* - (int) ch1*/; i++) { //starting at ch1, loops until ch2

        if (i % numberPerLine == 0) {      //max 10 characters per line
            System.out.println(i);
        }
        else {
            System.out.print(i + " ");
        }
    }
}

}
