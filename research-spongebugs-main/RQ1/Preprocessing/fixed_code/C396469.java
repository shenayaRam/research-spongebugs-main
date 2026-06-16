package com.sorald;

public class C396469{

private String[] array;  // Add this line as it's not necessary in this method

public static String[] concatTwoStringArrays(String[] s1, String[] s2){
    int i;
    for (i=0; i<s1.length; i++)
        array[i] = s1[i];
    int tempIndex =s1.length; 
    for (i=0; i<s2.length; i++)
        array[tempIndex+i] = s2[i];
    return array;
}//concatTwoStringArrays().