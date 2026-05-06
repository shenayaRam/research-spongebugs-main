package com.sorald;
public class VarArray
{

    private int[] myInts = null;

    private int[] getMyInts()
    {
        return myInts;
    }

    public VarArray(int[] arr)
    {
        myInts = arr;
    }

    public boolean equals(VarArray otherArray)
    {
        if (myInts == null && otherArray == null)
        {
            return true;
        }

        if (myInts == null || otherArray == null)
        {
            return false;
        }

        if (myInts.length != otherArray.getMyInts().length)
        {
            return false;
        }

        int[] otherMyInts = otherArray.getMyInts();
        for (int i = 0; i < myInts.length; i++)
        {
            if (myInts[i] != otherMyInts[i])
            {
                return false;
            }
        }

        return true;
    }
}

