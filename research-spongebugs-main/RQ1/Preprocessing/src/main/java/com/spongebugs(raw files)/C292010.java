package com.sorald;
public class C292010{
private boolean isLastItemZero(int[] numbers)
{
    boolean isLastItemZero = false;

    if ((numbers != null) && (numbers.length > 0))
    {
        isLastItemZero = numbers[numbers.length - 1] == 0;
    }

    return isLastItemZero;
}

}
