import java.util.concurrent.TimeUnit;

package com.sorald;
public class SimpleTask implements Runnable {
    private long value = 0;
    private volatile static int oneSecondCompleted = 0;

    public SimpleTask(long lValue) {
        this.value = lValue;
    }
    @Override
    public void run() {
        while (oneSecondCompleted <= 1){
            if (oneSecondCompleted == 1){
                while (oneSecondCompleted == 1){
                    this.value++;
                }
            }
        }
        System.out.println(Thread.currentThread().getName() +" Value :"+value);
    }

    public static void main(String args[]){

        SimpleTask task1 = new SimpleTask(0);
        SimpleTask task2 = new SimpleTask(0);
        SimpleTask task3 = new SimpleTask(0);
        SimpleTask task4 = new SimpleTask(0);

        Thread thread1 = new Thread(task1,"Thread1");
        Thread thread2 = new Thread(task2,"Thread2");
        Thread thread3 = new Thread(task3,"Thread3");
        Thread thread4 = new Thread(task4,"Thread4");

        thread1.start();thread2.start();thread3.start();thread4.start();

        oneSecondCompleted = 1;
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            if (oneSecondCompleted != 2){
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
        oneSecondCompleted = 3;
    }
}