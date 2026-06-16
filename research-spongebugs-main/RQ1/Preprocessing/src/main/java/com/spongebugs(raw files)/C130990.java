package com.sorald;


class MyClassName
{
    static {
        System.loadLibrary("myByteArrayModule");
    }

    public static native byte[] getByteArray();
}

