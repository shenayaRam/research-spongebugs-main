package com.sorald;
public class C307850{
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
        return null;
    }

}
