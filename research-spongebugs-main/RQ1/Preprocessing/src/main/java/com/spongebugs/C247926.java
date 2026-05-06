package com.sorald;
public class C247926{
private int modExp(int a, int b, int m) {
    if (b == 0) return 1;
    if (b == 1) return a % m;
    return (a * modExp(a, b-1, m)) % m;
}

}
