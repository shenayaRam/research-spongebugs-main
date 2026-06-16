package com.sorald;

public class C366373 {
    private byte b1, b2, b3, b4;
    // Initialize private variables with default values
    public C366373() {
        this.b1 = 0;
        this.b2 = 0;
        this.b3 = 0;
        this.b4 = 0;
    }
    
    // Public method to set parameters
    public static byte setParameters(int b1, int b2, int b3, int b4) {
        byte result = (byte) b1;
        result |= (b2 & 0x01) << 1;
        result |= (b3 & 0x03) << 2;
        result |= (b4 & 0x0f) << 4;
        return result;
    }
}