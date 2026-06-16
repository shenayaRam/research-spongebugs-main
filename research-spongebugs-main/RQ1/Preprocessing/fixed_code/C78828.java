package com.sorald;

public class C78828 {
    // Private constructor to hide the implicit public one.
    private C78828() {
        throw new RuntimeException("oops");
    }

    static void eatAnException() {
        try {
            throw new RuntimeException("oops");
        } finally {
            return;
        }
    }
}