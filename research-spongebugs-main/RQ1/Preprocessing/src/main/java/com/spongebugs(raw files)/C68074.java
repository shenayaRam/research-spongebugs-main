package com.sorald;
public class C68074{
String num = "1234.567";

int dotLocation = num.indexOf(".");
int wholeNum = Integer.parseInt(num.substring(0, dotLocation)); 

String answer = (wholeNum / 10) + " * 10 + " + (wholeNum % 10); 

}
