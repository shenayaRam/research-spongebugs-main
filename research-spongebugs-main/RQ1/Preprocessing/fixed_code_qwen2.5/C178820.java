import java.util.concurrent.atomic.AtomicInteger;

package com.sorald;

class C178820 {
    private static final AtomicInteger lock = new AtomicInteger(0);

    public C178820() {
        if (DEBUG) {
            System.out.println("Constructor called");
        }
        // <end issue>
    }

    // <end code>
}