import java.time.LocalDateTime;
import java.util.Date;

package com.sorald;

class C135542 {
    private final static LocalDateTime TIME_ENTRY = LocalDateTime.now();
    private final static Date ENTRY_ENTERED = DATE_ENTRY.toInstant().toLocalDate();

    public static void main(String[] args) {
        System.out.println("Time Entry: " + TIME_ENTRY);
        System.out.println("Entry Entered: " + ENTRY_ENTERED);
    }
}