Add a private constructor to hide the implicit public one.


package com.sorald;
public class C94352 {
    private static final long serialVersionUID = 123456;

    private C94352() {
        throw new IllegalArgumentException("C94352 should not be instantiated.");
    }

    public static C94352 getInstance() {
        return new C94352();
    }
}