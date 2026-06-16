package com.sorald;

import java.util.concurrent.atomic.AtomicBoolean;

public class C252258 {
    private static final AtomicBoolean cmdOn = new AtomicBoolean(false);
    private static final AtomicBoolean cmdOff = new AtomicBoolean(false);

}



package com.sorald;

import java.util.concurrent.atomic.AtomicBoolean;

public class C252258 {
    private final AtomicBoolean cmdOn;
    private final AtomicBoolean cmdOff;

    public C252258() {
        this.cmdOn = new AtomicBoolean(false);
        this.cmdOff = new AtomicBoolean(false);
    }

}