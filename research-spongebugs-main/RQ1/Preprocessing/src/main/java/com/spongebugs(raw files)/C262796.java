package com.sorald;
class SmartCounter {
    private int id = 1;

    public SmartCounter() {
        this.id = 1;
    }

    public SmartCounter(int id) {
        this.id = id;
    }

    public String smartCounter() {
        return String.format("ABCD%09dXYZL", id++);
    }
}

