package com.sorald;

import java.util.concurrent.Synchronized;

public class C180273 {

    private boolean running;

    public static void launchTask() {
        synchronized(running) {
            if (running) return;
            running = true;
        }
        //DOSTUFF
        running = false;
    }
}