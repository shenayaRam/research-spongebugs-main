package com.sorald;
public class Primzahlen {

public static void main(String[] args){

calculate_primenumber(10);

}

static void calculate_primenumber(int a) {

int primesFound = 0;
boolean isprimenumber;


for(int i = 2; primesFound < a; i++){
    isprimenumber = true;
    for(int j = 2; j < i ; j++){
        if(i % j == 0){
            isprimenumber = false;
            break;
        }
    }

    if(isprimenumber){
        primesFound++;
        System.out.println(i);
    }
}

}

}

