package com.sorald;
public class C2072{
   private volatile boolean flag = false;

    public void overLoaded(){
       flag = true; // based on some condition
    }

    public boolean isOverLoaded(){
        return flag; // Accessed in your thread
    }

}
