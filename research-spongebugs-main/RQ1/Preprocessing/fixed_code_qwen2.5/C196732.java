package com.sorald;
public class C196732 {
    public static void main(String[] args) {
        String myString = "hey";
        for (int i = 1; i <= 9; i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(myString);
// <end issue>
        }
        System.out.println(sb.toString()); // prints "heyheyheyheyheyheyheyheyheyhey"
    }

}