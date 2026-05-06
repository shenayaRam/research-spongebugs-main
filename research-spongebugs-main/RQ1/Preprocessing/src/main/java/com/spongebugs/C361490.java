package com.sorald;
public class C361490{
public static void main(String[] args) {
    getRandomPrints("a,b,c,d".split(","));
}

public static void getRandomPrints(String[] args){
    for(String s : args)
       System.out.println(s);
}

}
