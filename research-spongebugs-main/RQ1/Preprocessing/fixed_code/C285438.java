package com.sorald;

public class C285438 {

    private static long nextWakeTime(long time) {
        if (time / 1000 % 5 == 0) { // current time is multiple of five seconds
            return time;
        }
        return (time / 1000 / 5 + 1) * 5000;
    }

    private static void waitUsingCalculatedTime() {
        long currentTime = System.currentTimeMillis();
        long wakeTime = nextWakeTime(currentTime);

        while (currentTime < wakeTime) {
            try {
                System.out.printf("Current time: %d%n", currentTime);
                System.out.printf("Wake time: %d%n", wakeTime);
                System.out.printf("Waiting: %d ms%n", wakeTime - currentTime);
                Thread.sleep(wakeTime - currentTime);
            } catch (InterruptedException e) {
// <end issue>
                if (!Thread.currentThread().isInterrupted()) {
                    throw e;
                }
            }
            currentTime = System.currentTimeMillis();
        }
    }

    private static void waitUsingSmallTime() {
        while (System.currentTimeMillis() / 1000 % 5 != 0) {
            try {
                System.out.printf("Current time: %d%n", System.currentTimeMillis());
                Thread.sleep(100);
            } catch (InterruptedException e) {
// <end issue>
                if (!Thread.currentThread().isInterrupted()) {
                    throw e;
                }
            }
            currentTime = System.currentTimeMillis();
        }
    }
}