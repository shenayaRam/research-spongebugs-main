package com.sorald;
public class C298953{
public static void main(String[] args) {
        int value = 456702; 
        int digit=0;
        do
        {
            digit = value % 10;
            value = value / 10;
            if(value!=0)
            System.out.print(digit+","); //i just want to get...2,0,7,6,5,4
            else
                System.out.print(digit);
        } while (value > 0);

    }

}
