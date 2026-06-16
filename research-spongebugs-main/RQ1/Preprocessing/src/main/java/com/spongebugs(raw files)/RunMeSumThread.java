package com.sorald;
public class RunMeSumThread extends Thread implements Runnable{

    int n;

    public RunMeSumThread(int n) {
        this.n = n;
    }

    @Override
    public void run() {
        for (int i = 0; i < n; i++) {
            System.out.print(i);
            System.out.print(" | ");
            System.out.print(Thread.currentThread().getName());
            System.out.println();
        }
    }
}

