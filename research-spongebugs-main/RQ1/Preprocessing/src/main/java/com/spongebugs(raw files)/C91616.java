package com.sorald;
public class C91616{
public static boolean isSorted (double [] list){

    for(int i=0; i<list.length-1; i++){
        if (list[i] > list[i+1]){
            System.out.println("Not Sorted");
            return false;
        }
    }

    return true;
}

}
