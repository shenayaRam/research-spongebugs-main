package com.sorald;
public class C313555{
public static void main(String agrs[]){
    String fr = "4544FF";

    String numbers= fr.substring(0, 4);
    String letters= fr.substring(4);

    System.out.println("It will shows 4544" + numbers);

    System.out.println("It will shows FF" + letters);

    int convertNumber = Integer.parseInt(numbers); //Convert to int

    System.out.println("" +convertNumber);

}

}
