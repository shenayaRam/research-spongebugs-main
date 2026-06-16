package com.sorald;
public class C292977{
public static void repeatThis(Runnable runnable, int times) {
    for (int i = 0; i < times; i++) {
        runnable.run();
    }
}

}
