package com.sorald;
public class C216389{
String str = "123.456mm";

String length = str.replaceAll("[^\\d.]+",""); // 123.456
String lengthMeasurement = str.replaceAll("[\\d.]+",""); // mm

}
