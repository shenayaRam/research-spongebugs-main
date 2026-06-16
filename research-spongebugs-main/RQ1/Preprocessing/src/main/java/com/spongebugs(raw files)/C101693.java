package com.sorald;
public class C101693{
public static int[] array(){
     int[]arr={0,1};  // arr is a reference(pointer) to [0,1]
     changeArr(arr);  // copy the reference and pass to changeArr()
     return arr;
}
public static void changeArr(int[]arr){ // Get the copy of reference, the copy also point to [0,1].
    arr[0]=100;  // Use the reference as a key to change the array [0,1]
    arr[1]=101;  // Use the reference as a key to change the array [0,1]
}

public static int m(){
   int m=0;  // m is a primitive type(int), it stays in its own address(eg. A1).
   changeM(m);  // Make a copy of m(we call it m'), the content of m' is 0, but its address(A2) is different from m. Pass m' to changeM().
   return m;
}
public static void changeM(int m){  // Get m'.
   m=100;  // No matter how to change m', will not affect m, because they are individual.
}

}
