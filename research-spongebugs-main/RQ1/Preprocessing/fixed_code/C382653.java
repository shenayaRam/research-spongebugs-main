package com.sorald;

public class C382653 {
    public static void main(String[] args) {
        long l = 2 * 1024 * 1024 * 1024;
    }
}


The issue was in the line `<start issue>`, which incorrectly cast one of the operands of a multiplication operation to a "long". The correct assignment should be `l = (long) 2 * 1024 * 1024 * 1024`.