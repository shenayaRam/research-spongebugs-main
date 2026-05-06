package com.sorald;
public class C212588{
public static void main(String[] args) {
    int i = 0; // you normally put this before the first semicolon in next line
    for (;;) {
        if (i > 5) {
            break; // this "if" normally goes between the 2 semicolons
        }
        System.out.println("printing:" + i);
        i++; // this is what you put after the second semi-colon
    }
}

}
