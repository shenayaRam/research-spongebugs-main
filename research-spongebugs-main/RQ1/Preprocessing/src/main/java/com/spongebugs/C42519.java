package com.sorald;
public class C42519{
public static <T> T cst(Class<? extends T> clazz)
{
    try 
    {
        return clazz.newInstance();
    }
    catch (InstantiationException | IllegalAccessException e) 
    {
        return null;
    }
}

}
