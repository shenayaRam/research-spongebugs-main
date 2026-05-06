package com.sorald;
public class C306508{
boolean foo = true || func();
boolean bar = false && func();

public boolean func() {
     System.out.println("short circuit"); //not gonna see that line
     return true;

}

}
