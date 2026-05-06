package com.sorald;
public class C142020{
public static void main(String arguments[]) {
    float myValue=5.1824203f;
    int rounded = Math.round(myValue);
    System.out.println("as int: " + rounded);
    float floated = (float) rounded;
    System.out.println("as float: " + floated);
}

}
