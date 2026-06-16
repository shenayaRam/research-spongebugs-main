package com.sorald;
public class C327107{
public static void main(String[] args) throws Exception 
{
    //part 1
    int i=1; // Remove this useless assignment to local variable "i". (CODE_SMELL, major)
    i = i++; // i=2 here i will be assigned with 2. increment will not affect

    //part 2
    int a = 1; // Remove this useless assignment to local variable "a". (CODE_SMELL, major)
    a = ++i; // a=3, i=4
    System.out.println(a + "\n" + i);
}