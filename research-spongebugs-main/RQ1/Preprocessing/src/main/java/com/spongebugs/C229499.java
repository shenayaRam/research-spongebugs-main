package com.sorald;
public class C229499{
public String getArgs(String[] args, int num){ //You can use a method if you want
    StringBuilder sb = new StringBuilder(); //We make a String Builder
    String prefix = ""; //We're going to store the space here
    for(int i = num; i < args.length; i++) { //We get all the arguments with a for loop
        sb.append(prefix); //We apply the space
        prefix = " "; //We save the space in our prefix string
        sb.append(args[i]); //We add the argument
    }
    return sb.toString(); //We return the message
}

}
