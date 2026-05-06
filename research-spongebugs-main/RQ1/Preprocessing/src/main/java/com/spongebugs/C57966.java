package com.sorald;
public class C57966{
String value = "1.68 70";
String[] splitValues = value.split("\\s+");

Double height = Double.parseDouble(splitValues[0]);
Double weight = Double.parseDouble(splitValues[1]);

}
