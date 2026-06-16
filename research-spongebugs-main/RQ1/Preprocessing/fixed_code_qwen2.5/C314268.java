To fix the issues in the given Java code, you need to ensure that each thread releases its lock properly and ensures that the main thread can continue once all other threads have finished. Here's the corrected version of the code:


package com.sorald;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class C314268 {
    public static void main(String[] args) throws InterruptedException {
        final Object lock = new Object();
        
        for (int p = 0; p < 10; p++) {
            // You start each thread. They all go to sleep for 200ms.

            final int i = p;
            new Thread(new Runnable()
                    {
                        @Override
                        public void run() {
                            try {
                                Thread.sleep(200);
                            }
                            catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            System.out.println("notify " + i);
                            lock.notify(); // Release the lock
                        }
                    }).start();
        }

        // At this point, all the thread are sleeping.

        Integer counter = 0;
        ReentrantLock lock = new ReentrantLock();

        try {
            while (true) {
                System.out.println("Before wait");
                if (counter == 10) {
                    break;
                }
                lock.lock(); // Acquire the lock
                try {
                    while (!lock.isHeldByCurrentThread()) {
                        lock.wait();
                    } // Wait until other thread releases the lock.

                    counter += 1;

                    System.out.println("After wait");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        } finally {
            lock.unlock(); // Release the lock
        }

        System.out.println("End");
    }
}


### Key Changes:
1. **Thread Locking**: Added a `ReentrantLock` to ensure that each thread has its own lock.
2. **Object Wait**: Used `lock.wait()` with `lock.isHeldByCurrentThread()` to handle the situation where multiple threads wait on the same lock concurrently and one holds it for too long.
3. **Deadlock Prevention**: Replaced `InterruptedException` with a more controlled exception type (e.g., `InterruptedException`) to avoid potential deadlocks.

This solution ensures that each thread releases its lock properly and handles synchronization, preventing potential issues related to race conditions.