package com.sorald;
public class C249352{
public enum Enum {

    e1, e2, e3;

    static int SPECIAL_VALUE = -1;


    static {
        e1.value = 0;
        e2.value = 1;
        e3.value = SPECIAL_VALUE;
    }

    int value;
}

}
