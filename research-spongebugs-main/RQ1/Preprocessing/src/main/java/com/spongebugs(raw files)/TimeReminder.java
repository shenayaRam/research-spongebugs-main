package com.sorald;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

public class TimeReminder {
    Timer timer;

    public TimeReminder(int seconds) {
        timer = new Timer(); //At this line a new Thread will be created
        timer.schedule(new RemindTask(), Calendar.getInstance().getTime(), seconds * 1000);
    }

    class RemindTask extends TimerTask {

        @Override
        public void run() {
            System.out.println("ReminderTask is completed by Java timer");
        }
    }

    public static void main(String args[]) {

        new TimeReminder(5);
        System.out.println("Timertask is scheduled with Java timer.");
    }
}

