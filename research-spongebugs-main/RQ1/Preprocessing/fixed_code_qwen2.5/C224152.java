package com.sorald;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.time.temporal.ChronoUnit;

public class C224152 {
    // <start issue>
    private static String formatSeconds(long seconds) {
        return (seconds != 1) ? String.format(
            "%d seconds", seconds) : "1 second";
    }
    // <end issue>
}