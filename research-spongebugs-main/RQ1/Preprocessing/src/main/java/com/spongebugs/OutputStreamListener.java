package com.sorald;
public class OutputStreamListener {

    private int byteCount = 0;

    public void bytesWritten(int byteCount) {
        this.byteCount += byteCount;
    }

    public int getByteCount() {
        return byteCount;
    }
}

