package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C399745 {
    private static final Object PRESENT = new Object();

    // Dummy value to associate with an Object in the backing Map
    private Object object;

    public C399745(Object object) {
        this.object = object;
    }

    // Remove this unused "PRESENT" private field. (CODE_SMELL, major)
    private static final Object PRESENT = new Object();

    public void setObject(Object object) {
        this.object = object;
    }

    public Object getObject() {
        return object;
    }
}