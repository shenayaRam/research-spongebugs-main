package com.sorald;
public class String4 {    
    public static void main(String[] args) {    
        int rows = 3;    
        mirrorTriangle(rows);    
    }    
    private static void mirrorTriangle(int rows) {    
        for(int i=1;i<=rows;i++)    
        {    
            for(int j=1;j<=i;j++)    
            {    
                System.out.print(i);    
                if(j>0&&j<i)    
                System.out.print("*");    
            }    
            System.out.println();    
        }    
        for(int k=rows;k>0;k--)    
        {    
            for(int l=1;l<=k;l++)    
            {    
                System.out.print(k);    
                if(l>0&&l<k)    
                    System.out.print("*");    
            }    
            System.out.println();    
        }    
    }    
}

