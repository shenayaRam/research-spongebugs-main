package com.sorald;
public class C363514{
 public static void length(int length,int width){ //this is mainly where i need help
    int num = length - 2; //num is for the spaces in between the two * in the middle
    int num2= width-2;

    while(num >= 0){ //I have no idea how to create the box effect
        System.out.print("x");
        while(num2 >= 0){
            System.out.print(" ");
            num2--;
        }
        System.out.print("x");
        System.out.println();

        num2=width-2;
        num--;
    }
}

}
