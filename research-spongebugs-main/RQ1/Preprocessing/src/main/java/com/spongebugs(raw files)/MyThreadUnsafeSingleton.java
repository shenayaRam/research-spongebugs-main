package com.sorald;
public class MyThreadUnsafeSingleton {
    private static MyThreadUnsafeSingleton instance;
    private MyThreadUnsafeSingleton() {
        //TODO some ctor logic
    }
    public static MyThreadUnsafeSingleton getInstance() {
        if (instance == null) {
            instance = new MyThreadUnsafeSingleton();
        }
        return instance;
    }
}

