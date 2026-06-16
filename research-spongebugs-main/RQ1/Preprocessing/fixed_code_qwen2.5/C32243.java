package com.sorald;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Represents a custom object with a private constructor to hide the implicit public one.
 */
public class C32243 {
    // Private constructor to hide the implicit public one. (CODE_SMELL, major)
    private C32243() {

        try {
            Field field = C32243.class.getDeclaredField("primitiveClass");
            method = field.getType().getConstructor(String.class);

            Object instance = method.invoke(null); // Call the constructor on the class
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("No private constructor found.", e);
        }
    }

    static native Class getPrimitiveClass(String name);
}