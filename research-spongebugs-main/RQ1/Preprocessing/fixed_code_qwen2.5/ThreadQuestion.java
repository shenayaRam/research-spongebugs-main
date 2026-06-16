package com.sorald;

public class ThreadQuestion {

    public volatile int number = 0;

    public static void main(String[] args) {
        ThreadQuestion q = new ThreadQuestion();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        number = 1;
        q.start();
    }

    public ThreadQuestion() {
        Thread t = new Thread(new Runnable() {

            @Override
            public void run() {
                System.out.println(number);             
            }
        });

        try {
            t.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        number = 1;     
        t.start();
    }
}