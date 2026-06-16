package com.sorald;
public class C101564 {
    private static final int BATCH_UNIT = 1 << 10;  // batch array size increment
    private static final int MAX_BATCH = 1 << 25;  // max batch array size;

    public static void main(String[] args) {
        System.out.println("Batch Unit: " + BATCH_UNIT);
        System.out.println("Max Batch: " + MAX_BATCH);
    }
}