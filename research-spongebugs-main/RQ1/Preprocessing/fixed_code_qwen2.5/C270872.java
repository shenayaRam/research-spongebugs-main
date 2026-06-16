package com.sorald;

import java.util.concurrent.atomic.AtomicFloat;

public class C270872 {
    private final AtomicFloat maxX = new AtomicFloat(1.0f);

    // <end issue>

    public void setMax(float newValue) {
        maxX.set(newValue);
    }

    public float getMax() {
        return maxX.get();
    }
}