package com.sorald;
public class C133620{
String s = "a,bn,c,st1,d,kr332,23,b4,46";
String find = ",c,";

String r = s.substring(s.indexOf(find)+find.length()); // st1,d,kr332,23,b4,46

}
