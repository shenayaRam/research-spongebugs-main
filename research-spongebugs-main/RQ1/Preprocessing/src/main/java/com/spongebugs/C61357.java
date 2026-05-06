package com.sorald;
public class C61357{
static int abs(int n) {
    return (n ^ (n >> 31)) + (n >>> 31);
}

}
