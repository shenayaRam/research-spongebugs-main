package com.sorald;
public class C240810{
// <end issue>

private static String checkCompound(String symbol) {
  if (symbol.length() == 5) {
    return symbol.substring(0, 2);
  } else if (symbol.length() == 4) {
    return symbol.substring(0, 1);
  }
  return "";
}

}