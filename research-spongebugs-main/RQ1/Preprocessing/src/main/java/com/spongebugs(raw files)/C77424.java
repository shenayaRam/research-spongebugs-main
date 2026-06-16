package com.sorald;
public class C77424{
public static void main(String[] args){

    int num1 = 4;
    int num2 = 2;
    int num3 = 3;
    int num4 = 10;

    int array[] = {num1, num2, num3, num4};

    for (int i = 0; i < array.length; i++)
    {
        for (int j = 0; j < array.length-1; j++)
        {
            if (array[j] > array [j+1])
            {
                int x = array[j];
                array[j] = array [j+1];
                array [j+1] = x;
            }
        }
    }

    for (int i = 0; i < array.length; i++)
    {
        System.out.println(array[i]);
    }
}

}
