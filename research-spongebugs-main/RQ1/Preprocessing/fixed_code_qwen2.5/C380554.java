package com.sorald;
public class C380554{

private C380554() {
    // Private constructor to prevent instantiation.
}

static int max(int first, int... remaining) {
    int max = first;
    for (int number : remaining)
        max = Math.max(max, number);
    return max;
}
}