package com.sorald;
public class C95758{
String fromLiteral = "bbb";                     // in pool
String fromNewString = new String(fromLiteral); // not in pool

}
