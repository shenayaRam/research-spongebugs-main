package com.sorald;

import java.util.Date;

public class C285425 {
    private Date lastTime;

    // no location update yet
    public void setLocation(long time) {
        this.lastTime = time;
    }

    public void updateTime() {
        if (lastTime == -1) {
            lastTime = System.currentTimeMillis();
        } else {
            long elapsedTime = System.currentTimeMillis() - lastTime;
            delta = elapsedTime / 1000; // fifteen seconds apart
            System.out.println("Updating location with elapsed time: " + elapsedTime + " milliseconds");
        }
    }

    public static void main(String[] args) {
        C285425 c = new C285425();
        c.setLocation(10L);
        c.updateTime();
    }
}