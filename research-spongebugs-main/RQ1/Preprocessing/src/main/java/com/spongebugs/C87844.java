package com.sorald;
public class C87844{
String str = "/xyz/abc[bcd(text(),\"string\")]";

String[] arr = str.split("(?<=\\G(?>\\w+|\\W))\\s*");

}
