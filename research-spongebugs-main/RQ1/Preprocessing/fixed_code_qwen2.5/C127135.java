package com.sorald;
public class C127135 {
// <end issue>
static void printWithDelay(int sec, String msg) {
    int count = 0;
    long eventTime = System.nanoTime() + ((long)Math.pow(10, 9)*sec);
    while (count < 10) {
        if (System.nanoTime() > eventTime) {
            System.out.println(msg + ": " + count++);
            eventTime = System.nanoTime() + ((long)Math.pow(10, 9)*sec);
        }
    }
}