package com.sorald;

import java.io.Serializable;

public class C77046 implements Serializable {
    private int position; // <fix> Change the name to "position" to match Java naming conventions.</fix>

    public C77046(int position) {
        this.position = position;
    }

    // Getters and Setters
    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }
}