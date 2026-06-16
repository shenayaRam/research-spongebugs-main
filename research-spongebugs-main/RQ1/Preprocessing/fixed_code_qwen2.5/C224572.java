package com.sorald;

import java.util.function.Consumer;

public class C224572 {
    private Consumer<String> myCallback;
    // <end issue>

    public void onMessage(String message) {
        if (myCallback != null) {
            myCallback.accept(message);
        }
    }
}