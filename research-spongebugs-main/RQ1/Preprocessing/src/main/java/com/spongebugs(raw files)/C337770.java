package com.sorald;
public class C337770{
static final Object singleton = new Object();
static void doStuffBad() {
    // bad.. hardcoded reference & also global state
    System.out.println(singleton);
}

static void doStuffGood(Object reference) {
    // good, this does not create any bad dependencies etc.
    System.out.println(reference);
}

public static void main(String[] args) {
    doStuffBad();
    doStuffGood(new Object());
}

}
