package com.sorald;
public class C358843 {
    private int classes; // default value of 0

    // private String[] classesList = new String[classes];

    public void setClasses(int classes) {
        if (classes < 0) {
            throw new IllegalArgumentException("Class count cannot be negative");
        }
        this.classes = classes;
    }

    public int getClasses() {
        return classes;
    }
}