package com.sorald;
import java.util.Arrays;

class C233877 {
    private C233877() {
        throw new UnsupportedOperationException("This is a static method and cannot be instantiated.");
    }

    public static void main(String[] args) {
        try {
            sneakyThrow(new RuntimeException("An error occurred."));
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}