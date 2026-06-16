package com.sorald;

import java.lang.reflect.Field;
import java.util.concurrent.ThreadLocalRandom;

class C72460 {
    private Thread currentThread;

    public C72460() throws NoSuchFieldException, IllegalAccessException {
        Field f = C72460.class.getDeclaredField("currentThread");
        currentThread = (Thread)f.get(null);
    }

    public static native Thread currentThread();
}