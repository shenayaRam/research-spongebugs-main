package com.sorald;
public class C241061{
public static void main(String[] args) {
    final String string = "\"GPSTime\":\"7/10/2014 5:44:23 AM\"";
    final String begin = "\":\"";
    final String end = "\"";
    final String substring = string.substring(string.indexOf(begin) + begin.length(), string.length() - end.length());

    System.out.println("substring = [" + substring + "]");
}

}
