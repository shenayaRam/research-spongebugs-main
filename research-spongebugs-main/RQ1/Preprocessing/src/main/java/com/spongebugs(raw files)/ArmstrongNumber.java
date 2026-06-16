package com.sorald;
    import java.util.Scanner;

    /* a number is armstrong if the sum of cubes if individual digits of 
    a number is equal to the number itself.for example, 371 is 
    an armstrong number. 3^3+7^3+1^3=371.
    some others are 153,370,407 etc.*/

    public class ArmstrongNumber {

      public static void main(String args[]){

        int input,store,output=0,modolus;
        Scanner in=new Scanner(System.in);
        System.out.println("Please enter a number for ckecking.");
        input=in.nextInt();
        store=input;
        while(input != 0){
            modolus=input%10;
            output=output+(modolus*modolus*modolus);
            input=input/10;
        }
        System.out.println(output);

                if(store == output){

                    System.out.println("This is an armstrong number.");
        } else{

            System.out.println("This is not an armstrong number.");
        }
        in.close();
    }

}

