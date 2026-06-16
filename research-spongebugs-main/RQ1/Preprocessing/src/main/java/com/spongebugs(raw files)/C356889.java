package com.sorald;
public class C356889{
public static int power(int x, int p) {
    if (p <= 0) {
        return 1;
    }
    return x * power(x, p - 1);
}

}
