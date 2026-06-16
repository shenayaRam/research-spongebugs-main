package com.sorald;

import java.util.concurrent.locks.*;

public class C124712 {
    private Lock someObjectMutex;
    
    public C124712() {
        this.someObjectMutex = new Object();
    }
}