package com.sorald;
public class StopWatch {

    private double startTime;

    private double endTime;

    public double start() {

        startTime = System.currentTimeMillis();
        return startTime;

    }

    public double stop() {

        endTime = System.currentTimeMillis();
        return endTime;

    }

    public double getElapsedTime(double endTime, double startTime) {
        return endTime - startTime;
    }

}

