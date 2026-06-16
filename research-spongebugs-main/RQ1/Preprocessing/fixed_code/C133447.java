package com.sorald;
import java.util.concurrent.ExecutorService;

public class C133447 {

    public ExecutorService executor = Executors.newFixedThreadPool(5);
    private volatile boolean cancelled;
    private volatile boolean done;

    public boolean cancel(boolean mayInterruptIfRunning) {
        if (cancelled || done) return false;
        cancelled = true;
        try {
            executor.shutdown();
            executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
            executor = Executors.newFixedThreadPool(5);
            cancelled = false;
            done = true;
        } catch (InterruptedException | BrokenBarrierException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public boolean isDone() {
        return done;
    }
}