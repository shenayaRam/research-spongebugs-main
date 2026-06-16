package com.sorald;
public class C290372{
public Integer isNumeric(String s)  
{  
    try  
    {  
       return Integer.valueOf(s);  
    }  
    catch(NumberFormatException nfe)  
    {  
       return 0;  
    }  
}

}
