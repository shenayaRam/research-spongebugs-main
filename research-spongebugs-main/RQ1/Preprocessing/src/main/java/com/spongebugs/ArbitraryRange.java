package com.sorald;
import java.util.Random;

public class ArbitraryRange {

     public static void main(String []args){
        int start = -10000;
        int end = -5000;

        Random rand = new Random();
        int r = rand.nextInt(end - start) + start;

        System.out.println(r);
     }
}

