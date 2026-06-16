package com.sorald;
public class Record {
    private int length;
    private String name;
    public Record(int length, String name) {
        this.length = length;
        this.name = name;
    }
    public int getLength() { return length; }
    public String getName() { return name; }
}

