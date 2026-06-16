package com.sorald;
public class C91333{
String yourString = "your string      " +
                "word2       " +
                "word3";

String test = yourString.trim().replaceAll("\\s+", " ");
String[] array = test.split(" |\r");

}
