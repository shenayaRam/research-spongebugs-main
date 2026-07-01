package com.sorald;

public class AirConditioner {

    private boolean isOn;
    private int temp;

    public AirConditioner() {
        this.isOn = false;
        this.temp = 0;
    }

    public void turnOn() {
        this.isOn = true;
    }

    public void turnOff() {
        this.isOn = false;
    }

    public boolean isOn() {
        return this.isOn;
    }

    public int getTemp() {
        return this.temp;
    }
}