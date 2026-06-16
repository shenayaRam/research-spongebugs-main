package com.sorald;
public class C312530{
public static boolean isNumeric(String str)  
{  
 try  
 {  
  double d = Double.parseDouble(str);  
 }  catch(NumberFormatException nfe)  
    {  
      return false;  
    }  
 return true;  
}

}
