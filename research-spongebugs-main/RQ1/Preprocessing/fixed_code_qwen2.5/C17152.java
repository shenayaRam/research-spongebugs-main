package com.sorald;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class C17152 {
    private StringBuilder elementValue; // removed unused field

    public void setValue(String value) {
        this.elementValue = new StringBuilder(value);
    }

    public String getValue() {
        return this.elementValue.toString();
    }
}