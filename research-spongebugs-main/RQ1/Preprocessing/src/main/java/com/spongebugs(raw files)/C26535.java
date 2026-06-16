package com.sorald;
public class C26535{
public String test(int a, int b) {

  String string = "";
  string = test(a, b).toString(); // Danger
  return string;
}

}
