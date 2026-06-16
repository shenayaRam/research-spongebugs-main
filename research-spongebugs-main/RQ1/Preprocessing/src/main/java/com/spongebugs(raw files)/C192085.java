package com.sorald;
public class C192085{
public static boolean isNumeric(String str)
{
  try  
  {  
    double d = Double.parseDouble(str);  
  }  
  catch(NumberFormatException nfe)  
  {  
    return false;  
  }  
  return true;
}

}
