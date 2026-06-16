package com.sorald;
public class C229500{
public String getArgs(String[] args, int num){ //You can use a method if you want
    StringBuilder sb = new StringBuilder(); //We make a String Builder
    for(int i = num; i < args.length; i++) { //We get all the arguments with a for loop
        sb.append(args[i]).append(" "); //We add the argument and the space
    }
    return sb.toString().trim(); //We return the message
}

}
