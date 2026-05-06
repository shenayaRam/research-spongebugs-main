package com.sorald;
public class C254937{
 public String mixStart(String str) { // expected return type String
  String first = str.substring(0, 1);
  String last  = str.substring(3);

  return last; // you are returning String now
}

}
