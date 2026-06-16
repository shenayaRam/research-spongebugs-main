package com.sorald;
public class C313932{
Object lock = new Object();
int value = 0;

public void increment(){
    synchronized(lock){value++;}
}

public void printValue(){
    synchronized(lock){System.out.println(value);}
}

}
