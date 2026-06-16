package com.sorald;
public class C330469{
public boolean sampleMethod(String str)
{
    if(str.length() < 2)
    {
        return true;
    }
    return str.charAt(0) == str.charAt(str.length()-1) && sampleMethod(str.substring(1,str.length()-1));
}

}
