package com.sorald;
public class C170402{
int[] a1 = null;
int[] a2 = {};
boolean r1 = a1.equals(a2);  // throws NPE
boolean r2 = a1 == a2;       // returns false

}
