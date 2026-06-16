package com.sorald;
public class C22729{
 public static void main(String args[]) {
   int [][] num = {{1,4,3,0,5},{2,4,7,8,10},{3,9,60,20,4}};

int row, col;

        for (row=0;row<3;row++){
            int sum = 0;
            int high=0,low=999999;
            for (col=0;col<5;col++){      
        System.out.print(num[row][col]+"|");
        sum =sum+num[row][col];
        if(num[row][col]>high)
        {
        high=num[row][col];
        }
        if(num[row][col]<low)
        {
        low=num[row][col];
        }
        }
        System.out.println("sum = "+sum); 
            System.out.println("higest:"+high+" and lowest="+low);
        }
    }

}
