package com.sorald;
public class C311371{
String path     = "Saxon Securitie/Logo/horse-logo.jpg_1413458235818";
int    index    = path.lastIndexOf("/");
String fileName = index == -1 ? null : path.substring(index + 1);

}
