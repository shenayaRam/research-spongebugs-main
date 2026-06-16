package com.sorald;

public class C292977{
    // No need for a private constructor here, as it's already protected by the superclass.
}

public static void repeatThis(Runnable runnable, int times) {
    for (int i = 0; i < times; i++) {
        runnable.run();
    }
}