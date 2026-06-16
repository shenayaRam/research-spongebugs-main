package com.sorald;
public class C91629{
public static boolean isSorted (double [] list) {
    boolean sorted = true;
    int i = 1;
    while (i < list.length && sorted) { 
        sorted = (list[i-1] > list[i]);
        i++;
    }
    return sorted;  
}

}
