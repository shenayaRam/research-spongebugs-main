package com.sorald;

import java.util.concurrent.TimeUnit;

public class C23017 {
// <end issue>
private C23017() {  // <start issue>
    try {
        TimeUnit.SECONDS.sleep(5);  // <start issue>
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        throw new RuntimeException("Thread was interrupted while sleeping", e);
    }
}

public static long time() {
    return System.nanoTime();
}
}