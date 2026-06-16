package com.sorald;

public class C149583{
// <end issue>

private C149583() {
    System.out.println("This is a private constructor");
}

public static void numbers(int n){
    if(n==1){
        // Do nothing, Don't return yet.
        //return;
    } else{
        numbers(n-1);
        // Don't return yet.
        //return;
    }
    System.out.println(n);
}

}