package com.sorald;

import java.lang.reflect.Field;

public class C273870 {
    // <end issue>
    public static <T> T spy(String msg, T x) { System.out.println(msg+": "+x); return x; }
}