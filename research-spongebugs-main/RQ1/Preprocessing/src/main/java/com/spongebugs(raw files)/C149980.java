package com.sorald;
public class C149980{
public boolean stopAtRange(double number, double current, double accuracy)
{
    if(Math.abs(current-number) <= accuracy)
    {
        return true;
    }
    return false;
}

}
