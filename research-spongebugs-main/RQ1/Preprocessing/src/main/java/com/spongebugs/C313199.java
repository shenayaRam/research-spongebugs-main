package com.sorald;
import java.util.*;
class AM{
    double s=0;int co=0;
    double p;
    public void show(){

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:-");
        p=sc.nextDouble();
        if(p!=-1&&p<=100){
            s+=p;
            co++;
            show();
        }
        else
        {
            System.out.println("The average is:-"+(s/co));
            System.out.println(co+" "+"numbers were entered.");

        }
    }
}

