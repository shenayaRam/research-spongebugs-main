package com.sorald;

class MyExceptions {
    private MyExceptions() {
        // Private constructor for static methods and fields.
    }

    static void myExceptionsThrower(String key) throws Exception {
        if("illegalstate".equals(key)) {
            throw new IllegalStateException("that's my IllegalStateException bro!");
        }
        else if("illegalaccess".equals(key)) {
            throw new IllegalAccessException("that's myIllegalAccessException bro!");
        }
        // etc...
    }
}