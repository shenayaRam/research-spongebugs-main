package com.sorald;
public class C287745{
String x = "foo12";

String result = x.replaceAll("[0-9]", "") + "|" + x.replaceAll("[a-zA-Z]", "");

}
