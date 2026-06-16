package com.sorald;

public class C165966 {
    static volatile boolean ready = false;

    public static void main(final String... args) throws InterruptedException {
        Thread t = new Thread() {
            public void run () {
                while (!ready) {
                    Thread.sleep(1);
                    System.out.println("Not thrown!");
                }
                catch (InterruptedException e) {
// <end issue>
                    System.out.println("Thrown!");
                }
            }
        };
        t.start ();
        Thread.sleep(100);
    }

}