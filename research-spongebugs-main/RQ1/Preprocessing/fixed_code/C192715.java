package com.sorald;

public class C192715 {
    private C192715() {
        if (broadcast == 4294967295L) {
            broadcast = 0;
        }
    }

    public void doSomething() {
        // <start issue>
        if (broadcast == 4294967295L) {
            broadcast = 0;
        }
        // <end issue>
    }
}