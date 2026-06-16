package com.sorald;
public class C122841{
private boolean isParseDoubleOk(String value) 
{
    try {
      value = value.replaceAll ( ",", "" );      // Add this line.
      Double.parseDouble(value.trim());
      return true;
    } catch (NumberFormatException nfe) {
      return false;
    }
}

}
