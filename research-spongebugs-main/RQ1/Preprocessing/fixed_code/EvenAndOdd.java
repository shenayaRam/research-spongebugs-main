package com.sorald;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class EvenAndOdd implements Runnable {

    public static final int MAX_RUNTIME_SECONDS = 3;

    public static void main(String[] args) {
        ExecutorService tp = Executors.newCachedThreadPool();
        AtomicInteger counter = new AtomicInteger();
        tp.execute(new EvenAndOdd(counter, true));
        try { Thread.sleep(500); } catch (Exception ignored) {}
        tp.execute(new EvenAndOdd(counter, false));
        tp.shutdown();
        boolean tpTerminated = false;
        try {
            if (tp.awaitTermination(MAX_RUNTIME_SECONDS, TimeUnit.SECONDS)) {
                tpTerminated = true;
                System.out.println("Finished.");
            }
        } catch (Exception e) {
        e.printStackTrace();
    } finally {
        if (!tpTerminated) {
            System.out.println("Forcing shutdown.");
            tp.shutdownNow();
        }
    }
}

public static final int MAX_COUNTER = 10;

private final boolean odd;
private final AtomicInteger counter;

public EvenAndOdd(AtomicInteger counter, boolean odd) {
    this.odd = odd;
    this.counter = counter;
}

@Override
public void run() {

    int emptyCycleCounter = 0;
    while (true) {
        int i = counter.get();
        if (i > MAX_COUNTER) {
            break;
        }
        if (i % 2 == (odd ? 1 : 0)) {
            System.out.println(i + (odd ? " odd" : " even"));
            counter.incrementAndGet();
        } else {
            emptyCycleCounter++;
            Thread.yield();
        }
    }
    System.out.println("Finished"  + (odd ? " odd" : " even") + " with " + emptyCycleCounter + " empty cycles.");
}
}