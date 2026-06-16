package com.sorald;
public class C95758{
    String fromLiteral;                     // in pool

    private String fromNewString = new String(fromLiteral); // not in pool

}