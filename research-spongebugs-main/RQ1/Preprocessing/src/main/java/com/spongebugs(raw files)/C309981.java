package com.sorald;
public class C309981{
public static void main(String[] args) throws InterruptedException {

    Thread t = new Thread() {
        public void run() {
            while (true) {}
        }
    };

    t.start();

    Thread.currentThread().interrupt();

    t.join();

}

}
