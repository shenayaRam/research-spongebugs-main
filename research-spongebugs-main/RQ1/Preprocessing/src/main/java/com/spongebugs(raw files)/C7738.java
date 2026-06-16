package com.sorald;
public class C7738{
public static void println(Object obj) {
    println(obj, "Initalized");
}
public static void println(Object obj, String s) {
    System.out.println(obj.getClass().getName() + " > " + s);
}

}
