package com.sorald;
import java.util.Random;

class AnythingButRandom {
    public static void main(String[] args)
    {
        Random dice = new Random();
        int number=0;

        for(int counter=1; counter<=10; counter++)
        {
            number = dice.nextInt(6);
            System.out.println(number);
        }
    }

}

