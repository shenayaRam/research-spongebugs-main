package com.sorald;
public class C343981{
private static boolean isWithinBounds(int... values) {
    boolean withinBounds = values.length > 0;
    for (int value : values) {
        withinBounds &= value > 0 && value < 256;
    }
    return withinBounds;
}

}
