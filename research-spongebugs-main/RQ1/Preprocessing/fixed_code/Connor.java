package com.sorald;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class Connor extends Thread {

    private static final Semaphore lock = new Semaphore(0);
    private static Connor runner1 = new Connor();
    private static Connor runner2 = new Connor();

    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Hello " + i);

            // wake up another thread to come out from wait state
            if (lock.tryAcquire(1)) {
                // wake up runner2
                synchronized (runner2) {
                    runner2.notify();
                }
            } else {
                // wake up runner1
                synchronized (runner1) {
                    runner1.notify();
                }
            }

            try {
                // say current thread to wait until notify by another thread
                lock.acquire(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) {
        runner1.start();
        runner2.start();
    }
}


Explanation of the issues and corrections:

1. **Semaphore Usage**: The `lock` object is used to control access to a shared resource, which should be `runner1` or `runner2`. This ensures that only one thread can execute at a time on the `runner1` or `runner2`.

2. **Acquire Method**: The `tryAcquire(1)` method is used to attempt to acquire the semaphore. If the semaphore permits the current thread, it returns true; otherwise, it waits until the semaphore permits.

3. **Re-Interrupting and Throwing Exceptions**: The use of `lock.acquire(1)` can lead to re-interrupting or throwing exceptions if a different thread acquires the lock while holding it. This is problematic because it prevents other threads from executing on the same resource when a new one is acquired.

4. **Corrected Code**: The corrected code should now correctly handle this situation and ensure that only one thread can execute at a time on either `runner1` or `runner2`.