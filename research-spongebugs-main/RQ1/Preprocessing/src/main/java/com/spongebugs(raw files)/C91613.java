package com.sorald;
public class C91613{
public static boolean isSorted (double [] list){

    boolean result = true;

    for(int i=1; i<list.length; i++) {
        if (list[i-1] > list[i]) {
            System.out.println("Not Sorted");
            result = false;
            break;
        }
    }

    return result;

}

}
