package com.sorald;
import java.util.Random;

public class DiceSimulation
{

    private static final String OUT_OF = " out of ";
    private static final String ROLLS = " rolls.";

    public static void main(String[] args)
    {
        final int NUMBER = 10000;

        Random generator = new Random();

        int die1Value;
        int die2Value;
        int count = 0;
        int snakeEyes = 0;
        int twos = 0;
        int threes = 0;
        int fours = 0;
        int fives = 0;
        int sixes = 0;

        do{
            die1Value = generator.nextInt(6) + 1;
            System.out.println("You rolled: " + die1Value);

            die2Value = generator.nextInt(6) + 1;
            System.out.println("You rolled: " + die2Value);

            if (die1Value == die2Value)
            { 
                if(die1Value == 1)
                {
                    snakeEyes++;
                } 
                else if (die1Value == 2)
                {
                    twos++;
                } 
                else if (die1Value == 3)
                {
                    threes++;
                } 
                else if (die1Value == 4)
                {
                    fours++;
                } 
                else if (die1Value == 5)
                {
                    fives++;
                } 
                else if (die1Value == 6)
                {
                    sixes++;
                }
            }
            count++;
        }while (count < NUMBER);

        System.out.println ("You rolled snake eyes " + snakeEyes +
                OUT_OF + count + ROLLS);
        System.out.println ("You rolled double twos " + twos +
                OUT_OF + count + ROLLS);
        System.out.println ("You rolled double threes " + threes +
                OUT_OF + count + ROLLS);
        System.out.println ("You rolled double fours " + fours +
                OUT_OF + count + ROLLS);
        System.out.println ("You rolled double fives " + fives +
                OUT_OF + count + ROLLS);
        System.out.println ("You rolled double sixes " + sixes +
                OUT_OF + count + ROLLS);
    }
}

