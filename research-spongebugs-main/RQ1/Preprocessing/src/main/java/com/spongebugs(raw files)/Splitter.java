package com.sorald;

import java.util.Vector;
public class Splitter {
/**
 * @param args
 */
public static void main(String[] args) {
    int[] array = {10, 1,2,3,10,4,5,10,6,7,10,8,10};
    Vector <int[]> result;

    result = split(array,10);
    for (int i = 0; i < result.size(); i++) {
        int[] split = result.get(i);
        System.out.println("Array " + i);
        for (int j=0; j<split.length; j++) {
            System.out.println(split[j]);
        }
    }
}

private static Vector<int[]> split(int[] array, int value) {
    Vector<int[]> result = new Vector<int[]>();
    int loc = 0;
    int start = 0;
    boolean isInside = false;
    while (loc < array.length) {
        if (array[loc] == value) {
            if (isInside) { // make array from start to here
                // make an array from start+1 to loc-1
                System.out.println(" .." + start + " " + loc + " v=" + array[loc] );

                int[] split = new int[loc - start - 1];
                for (int i = 0; i < split.length; i++) {
                    split[i] = array[start+1+i];
                }
                result.add(split);
                isInside = true;
            } 
            start = loc;
            isInside = true;
        }
        loc++;
    }
    return result;
}

}

