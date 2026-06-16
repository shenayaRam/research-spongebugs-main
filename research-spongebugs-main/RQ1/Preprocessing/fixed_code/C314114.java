package com.sorald;
import java.util.*;
class Enc{
    void disp(int no){
        int p=dig(no);
        int arr[]=new int[p];
        for(int j=0;j<p;j++)
            arr[j]=j+1;
        int i=0;
        int k=no,sum=0;
        int num=rev(no);
        while(i<p)
        {
            sum+=Math.pow((num%10),arr[i]);
            i++;
            num/=10;
        }
        System.out.println("The number is:-"+sum);
    }

    private static int dig(int q){
        int jk=q,sum1=0;
        while(jk>0)
        {
            sum1++;
            jk/=10;
        }
        return sum1;
    }

    private static int rev(int b){
        int mc=b,lo=0;
        while(mc>0)
        {
            lo=(lo*10)+(mc%10);
            mc/=10;
        }
        return lo;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n;
        Enc ob=new Enc();
        try{
            System.out.println("Enter the number in encrypted form:-");
            n=sc.nextInt();
            ob.disp(n);
        }catch(InputMismatchException exc){exc.printStackTrace();}
    }
}