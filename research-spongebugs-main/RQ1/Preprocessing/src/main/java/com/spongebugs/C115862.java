package com.sorald;
public class C115862{
public static void main(String[] args) {
    print(null, null);
    print(5.0, null);
    print(null, 2.0);
    print(5.0, 2.0);
}

public static void print(Double a, Double b) {
    System.out.printf("a=%f, b=%f result=%f\n", a, b, foo(a, b));
}

public static double foo(Double a, Double b) {
    return a == null
            ? b == null ? 0 : 9999
            : b == null ? 9999 : b - a;
}

}
