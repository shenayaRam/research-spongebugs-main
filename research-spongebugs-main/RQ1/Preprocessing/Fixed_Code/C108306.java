package com.sorald;

public class C108306 {

    private C108306() {
        // Prevent instantiation
    }

    public static void printCurrentFileAndLine() {
        final StackTraceElement[] ste = Thread.currentThread().getStackTrace();
        for (int i = 0; i < ste.length; i++) {
            if ("printCurrentFileAndLine".equals(ste[i].getMethodName())) {
                System.out.println("I just hit file@line: " + ste[i + 1].getFileName() + '@' + ste[i + 1].getLineNumber());
                break;
            }
        }
    }
}