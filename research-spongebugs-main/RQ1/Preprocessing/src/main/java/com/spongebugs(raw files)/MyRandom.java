package com.sorald;
    import java.security.SecureRandom;


public class MyRandom {
    final private static MyRandom singleton = new MyRandom();
    final private SecureRandom random = new SecureRandom();

    //it is important to keep this, so no one can make multiple instances of this class
    private MyRandom() {
    }

    final synchronized static public MyRandom getInstance() {
        return singleton;
    }
    final synchronized public int nextInt() {
        return random.nextInt();
    }
    final synchronized public long nextLong() {
        return random.nextLong();
    }
}

