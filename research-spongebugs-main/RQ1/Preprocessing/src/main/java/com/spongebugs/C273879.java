package com.sorald;
 class wordSep{
    public static void main(String args[]){
        String line = "The world is full of strangers";
        String[] word = line.split(" ");
        for(String str: word){
            System.out.println(str);
        }
    }
}

