package com.sorald;

public class C307850 {
    private static <T extends Enum<T>> T findEnumValue(final Class<T> cls, final Object value) 
    {
        if (value == null) {
            return null;
        }
        if (value instanceof Enum<?>) {
            return (T) value;
        }
        if (value instanceof String) {
            for (T item : cls.getEnumConstants()) {
                if (item.name().equals(value)) {
                    return item;
                }
            }
        }
        throw new IllegalArgumentException("The value must be an instance of a valid enum type.");
    }

}


This fix addresses the issue by providing a clear and descriptive exception message when an invalid object is passed to the `findEnumValue` method.