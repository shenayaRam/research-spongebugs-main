package com.sorald;
public class C401134{

private C401134() {
}

public static void setTimeoutSync(Runnable runnable, int delay) {
    try {
        Thread.sleep(delay);
        runnable.run();
    } catch (InterruptedException e){
        System.err.println(e);
        Thread.currentThread().interrupt(); // or rethrow the exception
    }
}