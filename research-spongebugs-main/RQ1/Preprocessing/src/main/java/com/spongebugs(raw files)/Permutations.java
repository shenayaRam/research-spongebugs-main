package com.sorald;
import java.util.Arrays;

/**
 *
 * @author David
 */
public class Permutations {

    /**
     * @param args the command line arguments
     */
    public static void permutations(int[] chararr,int start, int end)
    {
        System.out.println(Arrays.toString(chararr));
        if (start<end)
        {
            int i,j;
            for(i=end-2; i>=start; i--)
            {
                for(j=i+1; j<end; j++)
                {
                    Swap(chararr,i,j);
                    permutations(chararr,i+1,end);
                }
                Rotate_Left(chararr,i,end);
            }
        }
    }
    private static void Swap(int[] chararr,int i,int j)
    {
        int t;
        t = chararr[i];
        chararr[i] = chararr[j];
        chararr[j] = t;
    }

    private static void Rotate_Left(int[] chararr,int start,int end)
    {
        int tmp = chararr[start];
        for (int i=start; i < end-1; i++)
        {
            chararr[i] = chararr[i+1];
        }
        chararr[end-1] = tmp;
    }         

    public static void main(String[] args) {
        // TODO code application logic here
        int[] array = new int[10];
        for(int x = 0; x < array.length; x++)
            array[x] = x+1;
        permutations(array,0,array.length);

    }

}

