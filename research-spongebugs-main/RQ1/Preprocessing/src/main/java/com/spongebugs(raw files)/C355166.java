package com.sorald;
public class C355166{
public static void bla() {
     String s1 = "noo"; //s1 is a local variable that's never used
     String s2 = "onn";
     double d1 = 2.2;
     int i1 = 100;
     //s1, s2, d1 and i1 will be destroyed and garbage collected here
}

}
