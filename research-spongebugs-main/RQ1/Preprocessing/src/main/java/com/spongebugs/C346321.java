package com.sorald;
public class C346321{
public static boolean validTime(int hours, int minutes, int seconds) {
    if (hours <= 24 && minutes <= 60 && seconds <= 60) {
        if (hours >= 0 && minutes >= 0 && seconds >= 0) {
            return true;
        }
    }
    return false;
}

}
