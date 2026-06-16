package com.sorald;
public class C81853{
public static void main(String str[]){



        final int step = 3;

        for (int s = 0; s < 50; s += step * 2) {

            System.out.println("Even number");
            for (int i = 0; i < step; i++) {
                int val=(s + i * 2);
                if(val<=50)
                System.out.println(val);
            }


            System.out.println("Odd number");
            for (int i = 0; i < step; i++) {
                int val=(s + i * 2 + 1);
                if(val<=50)
                System.out.println(val);
            }
        }
 }

}
