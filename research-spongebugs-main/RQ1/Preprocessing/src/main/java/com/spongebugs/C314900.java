package com.sorald;
public class C314900{
public static void printChars(char ch1, char ch2, int numberPerLine) {
    for (int i = ch1; i <= (int) ch2; i++) { //starting at ch1, loops until ch2
        if ((i - ch1 + 1) % numberPerLine == 0) {      //max 10 characters per line
            System.out.println((char) i);
        }
        else {
            System.out.print((char) i + " ");
        }
    }
}

}
