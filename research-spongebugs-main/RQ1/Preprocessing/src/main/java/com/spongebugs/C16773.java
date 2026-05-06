package com.sorald;
public class C16773{
// use this to record when a process started
long start = System.currentTimeMillis();
// subsequent calls can be used to track how long something has been running?
long timeInMillis = System.currentTimeMillis() - start;

}
