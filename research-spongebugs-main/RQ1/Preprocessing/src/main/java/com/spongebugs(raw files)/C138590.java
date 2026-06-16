package com.sorald;
public class C138590{
public static void printTicket(int [] array)
{
    int i;
    for(i = 0; i < array.length ; i++)
    {
        if(i == array.length - 1){ //looks for last element
            System.out.print("MEGA:"); //adds word MEGA before last element
        }
        System.out.print(array[i] + " "); //prints all elements, last one after MEGA word
    }

}

}
