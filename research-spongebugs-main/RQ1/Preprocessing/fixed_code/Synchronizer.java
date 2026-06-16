package com.sorald;
public class Synchronizer
{
    private final long lastNanoTime;


    public Synchronizer()
    {
        this.lastNanoTime = System.nanoTime();
    }

    public static void timeInSync()
    {
        long nowTime = System.nanoTime();
        while(nowTime/1000000 - lastNanoTime /1000000 < 5000 )
        {
            nowTime = System.nanoTime();
        }    
    }
}