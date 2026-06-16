package com.sorald;
private C356437() {
    // Private constructor to prevent instantiation from outside the class.
}

public class C356437 {
public static void close(AutoCloseable... closeables) {
    for (AutoCloseable c : closeables) {
        try {
            if (c != null) {
                c.close();
            }
        } catch (Exception ex) {
            //do something, Logger or or your own message
        }
    }

}