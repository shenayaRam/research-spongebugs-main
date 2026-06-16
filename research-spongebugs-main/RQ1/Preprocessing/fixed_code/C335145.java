package com.sorald;
public class C335145 {
    protected C335145() {
        if (object1 == null || object2 == null) {
            throw new IllegalStateException("Object references cannot be null.");
        }
        this.object1 = object1;
        this.object2 = object2;
    }

    public static Object getObject1() {
        return object1;
    }

    public static void setObject1(Object obj1) {
        C335145.this.object1 = obj1;
    }

    public static Object getObject2() {
        return object2;
    }

    public static void setObject2(Object obj2) {
        C335145.this.object2 = obj2;
    }
}