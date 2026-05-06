package com.sorald;
public class C299143{
String fullNumber = "1-425-9854706";

String[] splitNumber = fullNumber.split("-");

String countryCode = splitNumber[0];  // 1
String areaCode = splitNumber[1];     // 425
String number = splitNumber[2];       // 9854706

}
