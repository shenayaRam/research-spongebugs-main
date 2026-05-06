package com.sorald;
public class C68681{
String s = "=== Kendo ===";
String repl = "$1" + System.getProperty("line.separator") + "_";
String newString = s.replaceAll("(?m)^(=.*=)$", repl); // $1\n_

}
