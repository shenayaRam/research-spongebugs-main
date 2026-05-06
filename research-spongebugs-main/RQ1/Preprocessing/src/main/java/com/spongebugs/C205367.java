package com.sorald;
public class C205367{
String s = "12";

String pattern = s.replaceAll("(.)", "(?=[^$1]*$1)");

}
