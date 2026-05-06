package com.sorald;
class Chat {

    int flag = 2;

    public synchronized void getTalk1(String msg) throws InterruptedException {
        if (flag == 2) {
            wait();
        }
        System.out.println(msg);
        flag = 2;
        notify();
    }

    public synchronized void getTalk2(String msg) throws InterruptedException {
        if (flag == 1) {
            wait();
        }
        System.out.println(msg);
        flag = 1;
        notify();
    }
}

