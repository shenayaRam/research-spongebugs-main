package com.sorald;
public class C168232{
String str = "line 1\n line 2\n line 3\n";

int newLineIndex = str.indexOf("\n");

String first = str.substring(0, newLineIndex);
String rest = str.substring(newLineIndex + 1);

}
