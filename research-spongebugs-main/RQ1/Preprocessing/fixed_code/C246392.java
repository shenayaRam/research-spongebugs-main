package com.sorald;
public class C246392 {
    private static final String privateString;

    // <start issue>
    public C246392() { // <-- no need to add constructor
        privateString = "Can I do it like this?"; // <-- like this
    }
    // <end issue>

    public static void example() {
        String privateString = "Can I do it like this?";
        // <end issue>
    }
}