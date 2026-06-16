package com.sorald;

public class C223348 {
    public static void main(String[] args) {
        System.out.println("main started");

        Thread t = new Thread(() -> {
            try {Thread.sleep(2000);} catch (InterruptedException consumeForNow) {}
            System.out.println("hello from run");
        });
        t.run();
        // <end issue>

        System.out.println("main ended");
    }
}