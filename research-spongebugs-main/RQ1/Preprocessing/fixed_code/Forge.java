package com.sorald;
import java.util.Random;

public class Forge {
    int chance = 0;

    public static void main(String[] args){
        Random rand = new Random(); // Remove this unused "rand" local variable. (CODE_SMELL, minor)
        
        for(int i=0; i<100; i++){
            if(rand.nextInt(2) == 0) {
                chance++;
            }
        }
    }
}