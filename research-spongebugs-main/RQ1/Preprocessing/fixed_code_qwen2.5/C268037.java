package com.sorald;
public class C268037{
// <end issue>
private C268037() {}
public static final boolean in(final int var, final int... vals) {
    for (int val : vals) {
        if (var == val) {
            return true;
        }
    }
    return false;
}
}