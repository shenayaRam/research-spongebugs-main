package com.sorald;
public class C379693{
String string = "myname:myemail: 12:30:00";
String firstSplit[] = string.split(" ");
String secondSplit[] = firstSplit[0].split(":");

String time = firstSplit[1];
String name = secondSplit[0];
String email = secondSplit[1];

}
