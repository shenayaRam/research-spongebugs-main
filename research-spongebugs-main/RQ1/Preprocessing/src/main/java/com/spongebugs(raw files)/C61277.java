package com.sorald;
public class C61277{
public enum Medicine {

    GENERAL_MEDICINE("general_medicine"), 
    PEDIATRICS("pediatrics");

    private final String value;

    Medicine(String v) {

        value = v;
    }

    public String value() {
        return value;
    }

    public static Medicine fromString(String v) {
        for (Medicine c : Medicine.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }
}

}
