package com.sorald;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class C155837 {
    public Runnable NameOfRunnable = new Runnable() {
        @Override
        public void run() {
            // TODO add code to refresh in background
            try {
                Thread.sleep(1000); // sleeps 1 second
                //Do Your process here.
            } catch (InterruptedException e) {
// <end issue>
                e.printStackTrace();
            }
        }

        private ScheduledExecutorService scheduler;

        public C155837() {
            scheduler = Executors.newScheduledThreadPool(1);
            scheduler.scheduleAtFixedRate(this::run, 0L, 1L, TimeUnit.SECONDS); // Runs every second
        }

        public void shutdown() {
            if (scheduler != null) {
                scheduler.shutdownNow();
            }
        }
    };

}