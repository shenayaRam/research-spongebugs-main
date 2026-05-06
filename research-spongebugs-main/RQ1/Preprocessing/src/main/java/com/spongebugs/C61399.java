package com.sorald;
public class C61399{
int abs(int v) {
    int mask = v >> Integer.SIZE - 1;

    return v + mask ^ mask;
}

}
