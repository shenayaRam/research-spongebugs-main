package com.sorald;
public class C118476{

    private static final String INDEX = "Index: ";

public static void main(String []args){  
    System.out.println(INDEX + indexOf('e', "apple", 0));
    System.out.println(INDEX + indexOf('x', "apple", 0));
    System.out.println(INDEX + indexOf('p', "Mississippi", 3));
    System.out.println(INDEX + indexOf('p', "Mississippi", 908));
}

public static int indexOf(char ch, String str, int idx) {
    // check for garbage data and incorrect indices
    if (str == null || "".equals(str) || idx > str.length()-1) 
        return -1;

    // check to see if we meet our condition
    if (ch == str.charAt(idx)) 
        return idx;

    // we don't match so we recurse to check the next character
    return indexOf(ch, str, idx+1);
}

}
