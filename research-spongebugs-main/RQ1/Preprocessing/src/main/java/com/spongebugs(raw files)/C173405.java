package com.sorald;
public class C173405{
Object o = new Integer(42);
String s = (String) o;  // compiles, but throws ClassCastException at runtime

}
