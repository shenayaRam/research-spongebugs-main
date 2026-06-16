package com.sorald;
public class C216355{
public static void main(String[] z)
    {
        int a[]={1,2,3,4,5,6,7,8,9};//first error initialize the array like this
        int min =0;
        int max =0;
        min = a[0];//1
        for(int i=1;i<a.length;i++)//2
        {
            if(a[i]<min)
            {
                min =a[i];
            }
        }
        System.out.println("min "+min);
        max = a[0];//3
        for(int i=1;i<a.length;i++)//4
        {
            if(a[i]>max)
            {
                max =a[i];
            }
        }
        System.out.println("max : "+max);
    }

}
