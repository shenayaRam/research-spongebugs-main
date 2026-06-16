package com.sorald;
public class C308433{
static int pow(int a, int b) {
    return powInner(a, b, 1);
}

static int powInner(int a, int b, int c) {
    return b > 0 ? powInner(a, b - 1, a * c) : c;
}

}
