package com.sorald;

public class C118476 {
    public static void main(String[] args) {
        System.out.println("Index: " + indexOf('e', "apple", 0));
        System.out.println("Index: " + indexOf('x', "apple", 0));
        System.out.println("Index: " + indexOf('p', "Mississippi", 3));
        System.out.println("Index: " + indexOf('p', "Mississippi", 908));
    }

    public static int indexOf(char ch, String str, int idx) {
        // check for garbage data and incorrect indices
        if (str == null || str.equals("") || idx > str.length()-1)
            return -1;

        // check to see if we meet our condition
        if (ch == str.charAt(idx)) 
            return idx;

        // we don't match so we recurse to check the next character
        return indexOf(ch, str, idx+1);
    }
}