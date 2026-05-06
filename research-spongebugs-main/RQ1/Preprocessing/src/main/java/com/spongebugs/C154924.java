package com.sorald;
public class C154924{
String finalText="";
public static boolean isNumber(String string)  
{  
  try  
  {  
    double d = Double.parseDouble(string);  
  }  
  catch(NumberFormatException e)  
  {  
    return false;  
  }  
  return true;  
}   

}
