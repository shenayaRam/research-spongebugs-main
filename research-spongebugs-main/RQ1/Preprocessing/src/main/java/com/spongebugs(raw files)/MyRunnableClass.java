package com.sorald;
public class MyRunnableClass implements Runnable {
    private static final Object lock = new Object();

    static int x = 30;
    int y = 0;

    @Override
    public void run() {
        for(int i=0;i<30;i++){
            getFromStash();
        }
    }

    public void getFromStash(){
        synchronized(lock){
            x--;
            y++;
        }
    }
}

