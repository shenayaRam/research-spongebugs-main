package com.sorald;
public class ThreadExample {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread());
        new Thread(new PrintThreadNameTask(), "thread-1").start();
        new Thread(new PrintThreadNameTask(), "thread-2").start();
    }
}

class PrintThreadNameTask implements Runnable {
    @Override
    public void run() {
        System.out.println(Thread.currentThread());
    }
}

