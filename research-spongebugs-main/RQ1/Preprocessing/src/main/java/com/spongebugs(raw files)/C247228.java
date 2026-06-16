package com.sorald;
public class C247228{
// At the start of the main thread, keep a reference

Thread mainThread;

public void mainThreadMethod()
{
    mainThread = Thread.currentThread();
    // ...
}

// In the relevant method, check the thread you're on

public void myMethod()
{
    if(Thread.currentThread().equals(mainThread))
    {
        throw new RuntimeException("Method called from main thread");
    }
    // ...
}

}
