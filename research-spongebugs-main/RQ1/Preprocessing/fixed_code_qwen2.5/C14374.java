package com.sorald;
public class C14374 {
    public static void main(String[] args) throws InterruptedException {
        final Thread th1 = new Thread(new Runnable() {
            public void run() {
                try {
                    Thread.sleep((long) (Math.random() * 1000));
                    System.out.println("Thread 1");
                } catch (InterruptedException e) {
// <end issue>
                    e.printStackTrace();
                }
            }
        });
        Thread th2 = new Thread(new Runnable() {
            public void run() {
                try {
                    Thread.sleep((long) (Math.random() * 1000));
                    System.out.println("Thread 2");
                } catch (InterruptedException e) {
// <end issue>
                    e.printStackTrace();
                }
            }
        });
        Thread th3 = new Thread(new Runnable() {
            public void run() {
                try {
                    Thread.sleep((long) (Math.random() * 1000));
                    System.out.println("Thread 3");
                } catch (InterruptedException e) {
// <end issue>
                    e.printStackTrace();
                }
            }
        });
        th1.start();
        th1.join();
        th2.start();
        th2.join();
        th3.start();
    }

}