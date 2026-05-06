package com.sorald;
public class C245020{
String str = "nameadress=johndoe&age=15&sex=female&adress=newyork163thdowntown&phone=+341431242";
String name = str.split("nameadress=")[1].split("&")[0];
String adress = str.split("adress=")[1].split("&")[0];
String phone = str.split("phone=")[1]; // This is the end of the String so we do not need to split("&")

}
