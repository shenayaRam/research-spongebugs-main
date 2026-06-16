package com.sorald;
public class C53966 {

    private static void reverseRecursively(char[] myCharArr, int next) {
        if (next >= myCharArr.length)
            return;

        // use recusion before printing in order to print in reversed order
        reverseRecursively(myCharArr, next + 1); 
        System.out.println(myCharArr[next]);
    }

    public static void main(String[] args) {
        char[] myCharArr = new char[]{3, 5, 7, 9};
        reverseRecursively(myCharArr, 0);
    }
}