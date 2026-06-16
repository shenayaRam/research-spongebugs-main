package com.sorald;
class DeadLock {
   public synchronized void foo(int i) {
    System.out.println("Processing :" + i );
    if(i == 0) while(true){
       try {
        Thread.sleep(1000);                 //1000 milliseconds is one second.
       } catch(InterruptedException ex) {
         Thread.currentThread().interrupt();
       }
    };
    System.out.println("Finished:" + i );
   }
}

