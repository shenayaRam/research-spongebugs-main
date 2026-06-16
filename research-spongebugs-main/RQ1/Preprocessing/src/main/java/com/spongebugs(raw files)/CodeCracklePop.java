package com.sorald;
public class CodeCracklePop {

public static void main(String[] args) {

int counter = 0;
int max = 100;

for (int i = 1; i <= max; i++){
    if (counter % 3 == 0 && counter % 5 == 0){ 
        System.out.println("CracklePop"); 
    } 
    else if (counter % 3 == 0) { 
        System.out.println("Crackle"); 
    }
    else if(counter % 5 == 0){ 
        System.out.println("Pop"); 
    }

    System.out.println(counter); 
    counter++;      
 }       

}

}

