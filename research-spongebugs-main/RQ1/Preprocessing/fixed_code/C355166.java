package com.sorald;

public class C355166 {

    String s1 = null; // s1 is a local variable that will be garbage collected

    String s2 = null; // s2 is a local variable that will be garbage collected

    double d1 = 0.0;
    int i1 = 0;
    // s1, s2, d1 and i1 will be destroyed and garbage collected here
}