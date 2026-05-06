package com.sorald;
public class C327107{
public static void main(String[] args) throws Exception 
{
    //part 1
    int i=1;
    i=i++;// i=1 here i will be assigned with 1. increment will not affect
    i=++i;// i=2 
    i=i++;// i=2
    System.out.println(i);

    //part 2
    i=1;
    int a=i++;// a=1, i=2
    a=++i;// a=3, i= 3
    a=i++;// a=3, i=4
    System.out.println(a+"\n"+i);
}

}
