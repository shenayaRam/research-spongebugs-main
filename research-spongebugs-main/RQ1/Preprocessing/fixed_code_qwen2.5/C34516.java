package com.sorald;

private C34516() {
    // Private constructor is not recommended for use in user-facing code and should be replaced with appropriate mechanisms.
}

public class C34516 {

    public static boolean isRow(int row, double[][] array)
    {
        boolean flag = false;

        if (array != null && array.length >= 0 && array.length > row)
        {
            if (array[row] != null)
            {
                flag = true;
            }
        }
        return flag;
    }
}