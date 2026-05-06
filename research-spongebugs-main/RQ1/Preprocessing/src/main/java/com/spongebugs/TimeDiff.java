package com.sorald;
import java.time.Duration;
import java.time.LocalTime;

public class TimeDiff {
    public static void main(String[] args) {
        LocalTime start = LocalTime.parse("05:53");
        LocalTime end = LocalTime.parse("17:57");
        // find the duration between the start and end times
        Duration duration = Duration.between(start, end);
        // add half the duration to the start time to find the midpoint
        LocalTime midPoint = start.plus(duration.dividedBy(2));
        System.out.println(midPoint);
    }
}

