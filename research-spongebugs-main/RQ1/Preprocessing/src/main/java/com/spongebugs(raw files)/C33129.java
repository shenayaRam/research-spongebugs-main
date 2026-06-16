package com.sorald;
public class C33129{
  private static String oOo(int OoO) {
    if (OoO == 1) return "1";
    return oOo(OoO - 1) + "+" + String.valueOf(OoO);
  }

}
