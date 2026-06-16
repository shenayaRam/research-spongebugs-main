package com.sorald;
public class C85658{
public enum AipType {
    Unknown(-1),None(0),AipMod(1),AipNoMod(2);
    private int value;

    private AipType(int value) {
        this.value = value;
    }
    public int getValue() {
        return this.value;
    }

    public static AipType fromValue(int value) {
        for (AipType at: values()) {
            if (at.getValue() == value) {
                return at;
            }
        }
        return null;
    }
};  

}
