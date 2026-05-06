package com.sorald;
public class C102489{
Integer[] conca(Integer[] array1, Integer[]array2)
{
    Integer[] tempo = new Integer[array1.length + array2.length];

    for(int i = 0; i < array1.length; i++)
    {
        tempo[i] = array1[i];
    }

    for(int i = array1.length; i < array2.length; i++)
    {
        tempo[i] = array2[i];
    }

    return tempo;
}

}
