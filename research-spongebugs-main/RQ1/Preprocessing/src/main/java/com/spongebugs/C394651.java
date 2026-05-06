package com.sorald;
public class C394651{
public void create() throws Exception
{
    try
    {
        throw new NullPointerException();
    }
    catch(NullPointerException ex)
    {
        // want to call any advice for printing ex.printStackTrace();           
    }

}

}
