package com.sorald;

import java.util.function.Supplier;

class C121337 {
    private Supplier<Object> factory;

    public C121337(Supplier<Object> factory) {
        this.factory = factory;
    }

    public static void addFactoryImpl(Object impl) {
        factory.get(); // <start issue>
    }
}