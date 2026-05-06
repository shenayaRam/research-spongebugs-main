package com.sorald;
public class C400913{
public String starOut(String str) {
  StringBuilder result = new StringBuilder("");
  for (int i=0; i<str.length(); i++) {
    if (!(str.substring(Math.max(0, i-1), Math.min(str.length(), i+2)).contains("*"))) result.append(str.charAt(i));
  }
  return result.toString();
}

}
