package com.sorald;

import java.util.Date;
import java.util.TimerTask;

public class C142035 {
    private long diff, start = System.currentTimeMillis();

    public void sleep(int fps) {
        if (fps > 0) {
            diff = System.currentTimeMillis() - start;
            long targetDelay = 1000 / fps;
            if (diff < targetDelay) {
                try {
                    Thread.sleep(targetDelay - diff);
                } catch (InterruptedException e) {}
// <start issue>
                throw new InterruptedException("Interrupted sleep due to an InterruptedException");
            }
            start = System.currentTimeMillis();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        C142035 c142035 = new C142035();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                c142035.sleep(5); // Example of using sleep method
            }
        };
        timer.schedule(task, 0, 1);
    }
}