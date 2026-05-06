package com.sorald;
class temp
    {
    public static void main(String args[])
    {
    Runtime rt = Runtime.getRuntime();


    System.out.println(rt.totalMemory());
    System.out.println(rt.freeMemory());
    System.out.println(rt.totalMemory() - rt.freeMemory());
    }}

