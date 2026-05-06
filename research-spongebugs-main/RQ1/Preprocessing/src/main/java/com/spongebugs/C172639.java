package com.sorald;
public class C172639{
enum Animal {
    DRAGON(5),
    SNAKE(6);

    private final int a;

    private Animal(int a){
        this.a = a;
    }

    public int getA(){
        return a;
    }
}

}
