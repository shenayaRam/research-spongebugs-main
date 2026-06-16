package com.sorald;

import javax.swing.JOptionPane;
import java.util.concurrent.TimeUnit;

public class MyAsyncState {

    private Boolean state;
    private Runnable task;

    public MyAsyncState(Runnable task) {
        this.task = task;
    }

    public void setResult(boolean b) {
        this.state = b;
        doIt();
    }

    private void doIt() {
        try {
            // do what you want 
            // show popup for example
            JOptionPane.showMessageDialog(null, "Result: " + state);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}