package com.sorald;
public class C340091{
public static void main(String[] args) {
    int n = 20;
    long result = 1;
    for ( int i = 1 ; i <= n ; i++ ) {
        result *= (i+n);
        result /= i;
    }
    System.out.println(result);
}

}
