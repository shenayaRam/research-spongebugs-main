package com.sorald;
public class C400913{
public String starOut(String str) {
  String result = "";
  for (int i=0; i<str.length(); i++) {
    if (!(str.substring(Math.max(0, i-1), Math.min(str.length(), i+2)).contains("*"))) result += str.charAt(i);
  }
  return result;
}

}
