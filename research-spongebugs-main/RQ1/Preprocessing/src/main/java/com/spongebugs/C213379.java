package com.sorald;
public class C213379{
void Method1(){
    //can run in parallel 
    synchronized(this){
        //cannot run in parallel.
    }
    //can run in parallel.
}
void Method2(){ 
    synchronized(this){
        //cannot run in parallel.
    }
}

}
