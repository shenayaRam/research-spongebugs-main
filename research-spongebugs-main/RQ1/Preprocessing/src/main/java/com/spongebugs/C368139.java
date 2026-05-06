package com.sorald;
public class C368139{
String s = "Drops 3:6-9";
String[] words = s.split(" ");
String[] words1 = words[1].split(":");
String[] words2 = words1[1].split("-");
String[] words3 = new String []{words[0], words1[0],words2[0], words2[1]};

}
