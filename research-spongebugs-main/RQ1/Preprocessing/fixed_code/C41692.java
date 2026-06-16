package com.sorald;

public class C41692{

private C41692() {
}

public static int fib2(int n) {
    int a = 0;
    int b = 1;
    while (n-- > 0) {
        int old_a;
        old_a = a;
        a = b;
        b = old_a + b;
    }
    return a;
}



package com.sorald;

public class C41692 {

private C41692() {
}

public static int fib2(int n) {
    int a = 0;
    int b = 1;
    while (n-- > 0) {
        int old_a;
        old_a = a;
        a = b;
        b = old_a + b;
    }
    return a;
}