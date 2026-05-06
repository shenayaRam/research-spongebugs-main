package com.sorald;
public class C276764{
public enum CustomLogLevel {
    ERROR("ERROR", 1),
    DEBUG("DEBUG", 2),
    INFO("INFO", 3),
    WARNING("WARNING", 4),
    IGNORE("IGNORE", 5);

    private String name;
    private int value;

    private CustomLogLevel(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }
}

}
