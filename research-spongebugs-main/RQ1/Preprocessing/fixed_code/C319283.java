package com.sorald;
public class C319283{
    static int getClosestToZero(int[] array)
    {
        int num = array[0];
        int absNum = Math.abs(num);
        for (int i = 1; i < array.length; ++i)
        {
            int newAbs = Math.abs(array[i]);
            if (newAbs < absNum || (newAbs == absNum && array[i]>=0))
            {
                absNum = newAbs;
                num = array[i];
            }
        }

        return num;
    }
}