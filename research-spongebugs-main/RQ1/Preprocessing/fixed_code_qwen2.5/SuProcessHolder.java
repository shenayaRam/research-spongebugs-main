package com.sorald;
public class SuProcessHolder {
    private static SuProcessHolder singletonInstance;

    public static SuProcessHolder getInstance() {
        if (singletonInstance == null) {
            synchronized (SuProcessHolder.class) {
                if (singletonInstance == null) {
                    singletonInstance = new SuProcessHolder();
                }
            }
        }
        return singletonInstance;
    }

    // store the state of the process here - this would be your Process and streams as above
    private static final int START_PROCESS = 10;
    private static final int END_PROCESS = 20;

    public void start() {
        System.out.println("Starting process with ID: " + START_PROCESS);
    }

    public void end(int id) {
        if (id == START_PROCESS) {
            System.out.println("Stopping process with ID: " + START_PROCESS);
        } else {
            System.out.println("Process was already stopped with ID: " + id);
        }
    }
}