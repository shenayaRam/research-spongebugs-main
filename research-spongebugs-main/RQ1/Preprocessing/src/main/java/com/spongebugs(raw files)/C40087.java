package com.sorald;
public class C40087{
String line = "shutdown 10 mins";
String[] split = line.split("\\s+"); // Split the String on one or more spaces
String cmd = split[0];
String time = split[1];
String timeframe = split[2];

}
