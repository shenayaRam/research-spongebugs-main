package com.sorald;

import java.util.HashSet;
import java.util.Set;

public class C165213 {
    private int id; // Removed since it is not used in the class

    public void setId(int id) {
        if (id <= 0) throw new IllegalArgumentException("Id cannot be negative or zero");
        this.id = id;
    }
}