package com.sorald;
public class C118464{
private static String subStringMethod(String value,String start, String end)
{
    return value.substring(value.indexOf(start)+start.length(), value.indexOf(end)).trim();
}

}
