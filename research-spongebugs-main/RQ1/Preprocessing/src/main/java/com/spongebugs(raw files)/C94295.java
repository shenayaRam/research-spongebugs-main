package com.sorald;
class AppleHolder {
    static private AppleHolder apple = null;
    // prevent any object construction outside of this class
    private AppleHolder() {
    }
    public synchronized AppleHolder getInstance() {
        if (null == apple) {
            apple = new AppleHolder();
        }
        return apple;
    }
}

