package com.sorald;
public class LongAsFloat
{
    public static void main(String[] args)
    {
        float previousFloatValue = 0;
        for (long i=1; i<Long.MAX_VALUE; i++)
        {
            float floatValue = i;

            if (floatValue == previousFloatValue)
            {
                System.out.println("Got "+floatValue+" for "+i+" and "+(i-1));
                break;
            }
            previousFloatValue = floatValue;
            if (i % 10000L == 0)
            {
                System.out.println("Checking "+i);
            }
        }
    }
}

