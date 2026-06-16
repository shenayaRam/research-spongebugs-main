package com.sorald;
public class C318075{
public static void main(String[] args)
{
    int[] a = {0, 1};
    int[] b = {2, 3};
    int[] c = new int[a.length + b.length];

    concatArray(a, b, c);

    for (int i : c)
    {
        System.out.println(i);
    }
}

/** Concatenates prefix and suffix into result which must be as large as both */
public static void concatArray(int[] prefix, int[] suffix, int[] result) 
{
     int prefixLength = prefix.length; 
     int suffixLength = suffix.length;

     if( result.length < prefixLength + suffixLength)
     {
         throw new IllegalArgumentException();
     }

     for (int i = 0; i< prefixLength; i++)
     {
         result[i] = prefix[i];
     }

     for (int i = 0; i< prefixLength; i++)
     {
         result[i+prefixLength] = suffix[i];
     }
}

}
