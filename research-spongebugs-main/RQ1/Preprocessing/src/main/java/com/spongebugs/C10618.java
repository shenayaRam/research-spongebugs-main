package com.sorald;
public class C10618{
public String getFoo() {
    String foo = System.getProperty("foo", "defaultFoo");

    return foo;
}

}
