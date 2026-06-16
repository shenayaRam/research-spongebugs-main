package com.sorald;
public class C140478{
String subject = "This is a      test string\r\nThis is another       test string";
String result = subject.replaceAll("(?=.*?[^\r\n])[\\s]{2,}", " ");;

}
