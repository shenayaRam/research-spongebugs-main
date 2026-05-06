package com.sorald;
public class C369323{
public static void main(String[] args) {
    String[] a = { "+", "-", "+", "-", "+", "-", "+" }; //horizontal bars
    String[] b = { "|", " ", "|", " ", "|", " ", "|" }; //vertical bars

    //both arrays are the same size, so either length will do, or just set the i < 7 in the second loop parameter
    for (int i = 0; i < a.length; i++) {

        //i % 2 = the remainder of i divided by 2, example: 1/2 = 0 with remainder 1, so 1 % 2 = 1
        //you will see this again if you ever try to alternate colors in a programmatically generated table row for example
        if (i % 2 == 0) {
            print(a);
        } else {
            print(b);
        }
    }
}
static void print(String[] array) {
    //for all but the last in the array, print inline
    for (int i = 0; i < array.length - 1; i++) {
        System.out.print(array[i]);
    }
    //for the last array index, append a newline
    System.out.println(array[array.length - 1]);
}

}
