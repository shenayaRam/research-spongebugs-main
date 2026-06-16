package com.sorald;
public class C287195{
enum Singleton{
INSTANCE("some string");

    private String myString;
    public void doStuff(){
        //......
    }
    public void doMoreStuff(){
        //......
    }

    Singleton (String myString_){
      myString = myString_;
    }
}

}
