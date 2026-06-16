package com.sorald;

public class ThreadA {

    public static Object lock = new Object();

    public static void main(String[] args){
        ThreadB b = new ThreadB();
        b.start();

        synchronized(lock){
            try{
                System.out.println("Waiting for b to complete...");
                lock.wait();
                }catch(InterruptedException e){
                    e.printStackTrace();
                }

                System.out.println("Total is: " + b.total);
            }
        }
    }

    class ThreadB extends Thread
    {
        int total;
        @Override
        public void run(){
            synchronized(ThreadA.lock){
                for(int i=0; i<100 ; i++){
                    total += i;
                }
//notify();
            }
        }
    }
}