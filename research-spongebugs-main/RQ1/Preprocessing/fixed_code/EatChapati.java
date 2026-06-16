package com.sorald;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class EatChapati {

    static int CHAPATI_PREPARE_TIME_MS = 100;
    static long RUN_TIME_MS = 2000;
    static long SHUTDOWN_TIME_MS = 500;
    static int CHAPATI_CONSUMERS = 5;
    static volatile boolean stop;

    public static void main(String[] args) {

        ExecutorService executor = Executors.newCachedThreadPool();
        for (int i = 0; i < CHAPATI_CONSUMERS; i++) {
            executor.execute(new ChapatiConsumer(i + 1));
        }
        try { Thread.sleep(RUN_TIME_MS); } catch (Exception ignored) {}
        stop = true;
        executor.shutdownNow();
        try { executor.awaitTermination(SHUTDOWN_TIME_MS, TimeUnit.MILLISECONDS); } catch (Exception ignored) {}
    }

// 1 producer making chapati's
// 'true' for a fair semaphore: longest waiting consumer gets served 
static Semaphore chapatiTurn = new Semaphore(1, true);
static AtomicInteger chapatiCount = new AtomicInteger();

static int getChapati(int consumerNumber) {

    int chapatiNumber = 0;
    boolean haveTurn = false;
    try {
        chapatiTurn.acquire();
        // start of 'synchronized' block
        haveTurn = true;
        Thread.sleep(CHAPATI_PREPARE_TIME_MS);
        chapatiNumber = chapatiCount.incrementAndGet();
        System.out.println("Chapati " + chapatiNumber + " prepared for consumer " + consumerNumber);
    } catch (Exception e) {
        // Triggered by executor.shutdownNow
        stop = true;
    } finally {
        if (haveTurn) {
            chapatiTurn.release();
            // end of 'synchronized' block
        }
    }
    return chapatiNumber;
}

static class ChapatiConsumer implements Runnable {

    int number;

    ChapatiConsumer(int number) {
        this.number = number;
    }

    public void run() {

        int chapatisConsumed = 0;
        while (!stop) {
            if (getChapati(number) > 0) {
                chapatisConsumed++;
            }
        }
        System.out.println("Consumer " + number + " stopped after consuming " + chapatisConsumed + " chapatis.");
    }
}