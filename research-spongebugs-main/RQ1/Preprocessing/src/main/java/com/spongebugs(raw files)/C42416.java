package com.sorald;
public class C42416{
public static String method1(String word, int number) {
    if (number < 1){
       return ""; // seems that if number is 0 or less, nothing will be printed
    }
    return word + method1(word, number-1);  
}

}
