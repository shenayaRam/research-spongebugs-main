package com.sorald;
public class C279511{
    String str ="Tuesday, 1st of May 2013";
    String arr[] = str.split(" ");
    String date = arr[1].substring(0,arr[1].length()-2);
    String month = arr[3];
    String year = arr[4];

}
