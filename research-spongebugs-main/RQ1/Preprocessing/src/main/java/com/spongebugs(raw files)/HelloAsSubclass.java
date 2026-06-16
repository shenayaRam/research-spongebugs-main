package com.sorald;


public class HelloAsSubclass
implements Runnable {
    @Override
    public void run() {
        System.out.println("hello from Runnable implementation!");
    }

    public static void main(String[] args) {
        try {
            Class<?> wildCls = Class.forName("test.HelloAsSubclass");

            Class<? extends Runnable> rSubtypeCls = (
                wildCls.asSubclass(Runnable.class)
            );

            Runnable r = rSubtypeCls.newInstance();
            r.run();

        } catch(
            ClassNotFoundException |
            InstantiationException |
            IllegalAccessException ex
        ) {
            ex.printStackTrace();
        }
    }
}

