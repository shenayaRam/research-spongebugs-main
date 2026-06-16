package com.sorald;
public class C65673{
    private C65673() {}

public static boolean isHex(String str)
{
    try
    {
        int val = Integer.parseInt(str, 16);
    }
    catch (Exception e)
    {
        return false;
    }
    return true;
}