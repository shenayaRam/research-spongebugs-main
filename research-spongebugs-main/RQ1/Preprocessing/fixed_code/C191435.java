package com.sorald;
public class C191435 {
    public static void main(String[] args) {

        Thread t = new Thread(new Runnable() {

            @Override
            public void run() {
                int count = 0;
                while(true)
                {
                    if(count == 30) //end at 30 second
                        break;

                    try {
                        Thread.sleep(1000);
                        System.out.println("updated");

                        ++count;
                    } catch (InterruptedException e) {
                        // Handle InterruptedException and possibly log or retry
                        e.printStackTrace();
                        t.interrupt(); // Set thread to stop execution
                    }
                }
            }
        }); 
    t.start();
}