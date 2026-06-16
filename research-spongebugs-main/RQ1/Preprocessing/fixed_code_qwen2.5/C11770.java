package com.sorald;

public class C11770{
    private int current = 1;
    // <end issue>

    private static void generateSequence(int num) {
        if(num == 1) {
            return;
        }

        if(num % 2 == 0) {
            generateSequence(num/2);
        } else {
            generateSequence(num*3+1); // I think it should be in else ;)
        }
    }

    public static void main(String[] args) {
        C11770 c = new C11770();
        c.generateSequence(10);
    }
}