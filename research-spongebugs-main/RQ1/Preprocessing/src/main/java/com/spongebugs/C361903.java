package com.sorald;
public class C361903{
public static void main (String[] args)
{
    int height = 9; // Height of triangle
    char ch = '*';

    for(int currHeight = 0; currHeight <= height; currHeight++)
    {
        for(int space = 0; space < currHeight; space++)
        {
            System.out.print(" ");
        }

        int requiredStars = (height - currHeight) * 2 + 1;
        for(int stars = 0; stars < requiredStars; stars++)
        {
            System.out.print(ch);
        }
        System.out.println();
    }
}

}
