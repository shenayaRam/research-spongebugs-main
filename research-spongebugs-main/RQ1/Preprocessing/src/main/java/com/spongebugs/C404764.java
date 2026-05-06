package com.sorald;
public class C404764{
public static void main(String[] args) 

{

    int i=6;
    int n=i;
    int r=0;
    while(i>0){
    i--;

if(i>0 && n%i==0){
    if (i!=0)
        r=r+i;
}

    }   
    System.out.println(r);
    if (r==n)
        System.out.println("its True");
    else
        System.out.println("its False");
}

}
