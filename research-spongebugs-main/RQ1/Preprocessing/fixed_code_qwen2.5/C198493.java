package com.sorald;

import java.util.Objects;

public class Triple {

    // Remove unused private fields.
    private String name;
    private double d1;
    private double d2;

    public Triple(String name, double d1, double d2) {
        this.name = name;
        this.d1 = d1;
        this.d2 = d2;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Triple other = (Triple) obj;
        return Objects.equals(name, other.name)
                && Objects.equals(d1, other.d1)
                && Objects.equals(d2, other.d2);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, d1, d2);
    }
}