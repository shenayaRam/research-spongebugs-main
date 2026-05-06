package com.sorald;
public class C122845{
private boolean isParseDoubleOk(String value)
{
    try
    {
        Double.parseDouble(value.replace(",", "."));
        return true;
    }
        catch (NumberFormatException nfe)
    {
        return false;
    }
}

}
