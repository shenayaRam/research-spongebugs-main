package com.sorald;
public class C336461{
public static void twice(int[] a, int[] b, int[] c) {
    int[] a1 = removeDuplicates(a);
    int[] b1 = removeDuplicates(b);
    int[] c1 = removeDuplicates(c);

    int totalLen = a1.length + b1.length +c1.length;
    int[][] keyValue = new int[totalLen][2];

    int index = 0;
    for(int i=0; i<a1.length; i++, index++)
    {
        keyValue[index][0] = a1[i]; //Key
        keyValue[index][1] = 1;     //Value
    }

    for(int i=0; i<b1.length; i++)
    {
        boolean found = false;
        int tempIndex = -1;
        for(int j=0; j<index; j++)
        {
            if (keyValue[j][0] == b1[i]) {
                found = true;
                tempIndex = j;
                break;
            }
        }

        if(found){
            keyValue[tempIndex][1]++;
        } else {
            keyValue[index][0] = b1[i]; //Key
            keyValue[index][1] = 1;     //Value
            index++;
        }
    }

    for(int i=0; i<c1.length; i++)
    {
        boolean found = false;
        int tempIndex = -1;
        for(int j=0; j<index; j++)
        {
            if (keyValue[j][0] == c1[i]) {
                found = true;
                tempIndex = j;
                break;
            }
        }

        if(found){
            keyValue[tempIndex][1]++;
        } else {
            keyValue[index][0] = c1[i]; //Key
            keyValue[index][1] = 1;     //Value
            index++;
        }
    }

    for(int i=0; i<index; i++)
    {
        //if(keyValue[i][1] == 2)
        if(keyValue[i][1] >= 2)
        {
            System.out.print(keyValue[i][0]+" ");
        }
    }
}

public static int[] removeDuplicates(int[] input) {
    boolean[] dupInfo = new boolean[500];//Array should not have any value greater than 499.
    int totalItems = 0;

    for( int i = 0; i < input.length; ++i ) {
        if( dupInfo[input[i]] == false ) {
            dupInfo[input[i]] = true;
            totalItems++;
        }
    }

    int[] output = new int[totalItems];
    int j = 0;
    for( int i = 0; i < dupInfo.length; ++i ) {
        if( dupInfo[i] == true ) {
            output[j++] = i;
        }
    }
    return output;
}

}
