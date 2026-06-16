package com.sorald;
public class C396637 {

private C396637() {
    // Private constructor to ensure that only objects can be created
}

public static int max(int a, int b, int c, int d) {
    return (a > b && a > c && a > d ? a : b > c && b > d ? b : c > d ? c : d);
}