package com.sorald;
public class C361488{
public static void main(String[] args) {
    getRandomPrints("a" , "b" ,"c" , "d");
}

public static void getRandomPrints(String... args){//varargs to handle csv as array
    for(String s : args)
       System.out.println(s);
}

}
