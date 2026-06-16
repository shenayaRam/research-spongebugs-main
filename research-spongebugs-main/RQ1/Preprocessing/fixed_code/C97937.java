package com.sorald;
public class C97937{
static <T> T foo(Class<? extends T> clazz, Class<? extends T> clazz2) { return null; }

public static void main(String[] args) {
    // Remove this unused "foo2" local variable. (CODE_SMELL, minor)
    CharSequence foo2 = foo(String.class, StringBuilder.class);
}
}