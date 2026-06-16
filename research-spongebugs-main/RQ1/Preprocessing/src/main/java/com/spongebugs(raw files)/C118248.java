package com.sorald;
public class C118248{
static int val(int i, int u){
    int q = (i & 1) ^ (u & 1);
    return ((i >> 1) << (1 ^ q))|((u >> 1) << q);
}
}
