package com.sorald;
public class C374275{
public static void main(String[] args) {
    for (int c = 1; c <= 10; c++) {
        System.out.println(printPadded(11 - c, '*',  (c - 1) * 2, ' '));
    }
    for (int f = 10; f >= 2; f--) {
        System.out.println(printPadded(11 - f, '*',  (f - 1) * 2, ' '));
    }
}

public static String printPadded(int padCount, char padCharacter, 
          int middleCount, char middleCharacter) {
    StringBuilder s = new StringBuilder(padCount * 2 + middleCount);
    for (int i = 0; i < padCount; i++) {
        s.append(padCharacter);
    }
    for (int i = 0; i < middleCount; i++) {
        s.append(middleCharacter);
    }
    for (int i = 0; i < padCount; i++) {
        s.append(padCharacter);
    }
    return s.toString();
}

}
