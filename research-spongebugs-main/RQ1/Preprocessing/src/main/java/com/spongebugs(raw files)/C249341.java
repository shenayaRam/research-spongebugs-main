package com.sorald;
public class C249341{
public enum Enum
{
    e1(0),
    e2(1),
    e3(-1);

    public static int SPECIAL_VALUE = e3.value;

    int value;

    private Enum(int value)
    {
        this.value = value;
    }
}

}
