package com.sorald;
public class C226974{
    public static void main(String[] args) throws Exception
    {
        int[] arr = {7, 3, 1, 6, 7, 1, 7, 6, 5, 3, 1, 3, 3, 1, 6, 2, 3, 1, 6, 7, 1, 7, 6, 5, 3, 1, 3, 3, 1, 6, 2, 4, 1, 6, 7, 1, 7, 6, 5, 3, 1, 3, 3, 1, 6, 2, 4, 9};

        int counter = 0;
        int product = 1;
        for (int i : arr)
        {
            if (counter < 16)
            {
                product *= i;
                counter++;
            }

            if (counter >= 16)
            {
                System.out.println(product);
                product = 1;
                counter = 0;
            }
        }
    }

}
