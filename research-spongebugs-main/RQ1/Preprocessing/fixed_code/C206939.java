package com.sorald;

class C206939 {
    private C206939() {}

    static int count(char c) {
        return c >= '3' && c <= '9' ? c : -1;
    }
}