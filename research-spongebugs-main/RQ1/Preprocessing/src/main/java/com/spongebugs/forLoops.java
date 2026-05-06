package com.sorald;
public class forLoops{

    public static void main(String args[]){

        //Initialisation
        int level = 0;
        int increase = 35000;
        int total = 10000;

        //For Loop
        for(int i = 0; i < 100; i++){

            total += increase; //Same as total = total + increase;
            level++;
            System.out.println(total);

        if(level >= 50){

            increase = 45000;

        }
        }
    }
 }

