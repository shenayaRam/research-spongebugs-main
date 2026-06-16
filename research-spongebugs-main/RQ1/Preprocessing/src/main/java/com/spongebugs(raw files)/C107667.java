package com.sorald;
public class C107667{
final int SIZE = 3;
final String[] a = new String[SIZE];

void doStuff(String s){}

void useLength(){
    for (int i = 0; i < a.length; i++) {
        doStuff(a[i]);
    }
}

void useConstant(){
    for (int i = 0; i < SIZE; i++) {
        doStuff(a[i]);
    }
}

void useForEach(){
    for (String s : a) {
        doStuff(s);
    }
}

}
