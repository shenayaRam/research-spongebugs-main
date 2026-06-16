package com.sorald;

public class C174857 {
    public static void main(final String[] args) {
        int i = 2;
        // System.out.println(i++ + i + ++i + i++);
        int temp;

        temp = i++;
        System.out.println(temp); // 2 since [temp = 2] [i = 3]
        temp = i;
        System.out.println(temp); // 3 since [temp = 3] [i = 3]
        temp = ++i;
        // temp = i++;
// <end issue>
        System.out.println(temp); // 4 since [temp = 4] [i = 5]
    }
}