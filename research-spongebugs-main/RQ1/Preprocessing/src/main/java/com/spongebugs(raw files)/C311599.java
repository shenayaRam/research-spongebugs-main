package com.sorald;
public class C311599{
private boolean isNumeric(String number)
{
    try
    {
        Integer.parseInt(number);
        return true;
    }
    catch(NumberFormatException e)
    {
        return false;
    }
}

}
