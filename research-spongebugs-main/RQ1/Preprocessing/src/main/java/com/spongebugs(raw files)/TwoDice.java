package com.sorald;
import java.util.Random;

public class TwoDice 
{
    public static void main(String[] args) 
    {
        Random randomNumbers = new Random();
        int[] frequency = new int[13];

        for (int roll = 1; roll <= 36000000; roll++)
        {
            ++frequency[1 + (randomNumbers.nextInt(6)) + (1 + randomNumbers.nextInt(6))];
        }

        System.out.printf("%s%10s\n", "Face", "Frequency");

        for(int face = 2; face < frequency.length; face++)
        {
            System.out.printf("%4d%10d\n", face, frequency[face]);
        }
    }
}

