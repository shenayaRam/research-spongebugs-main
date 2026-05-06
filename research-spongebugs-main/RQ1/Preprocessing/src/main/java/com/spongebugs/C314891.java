package com.sorald;
public class C314891{
public static void printChars(char ch1, char ch2, int numberPerLine) {
    for (char i = ch1; i <= ch2; i++) {
        System.out.printf("%c ", i);
        if ((1 + i - ch1) % numberPerLine == 0) {
            System.out.println();
        }
    }
}

public static void main(String[] args) {
    printChars('1', 'Z', 10); 
}

}
