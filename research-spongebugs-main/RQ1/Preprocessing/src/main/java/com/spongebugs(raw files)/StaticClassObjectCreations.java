package com.sorald;
public class StaticClassObjectCreations {

    public static void doSomeThing() {
        System.out.println("here");
    }
    public static void main(String[] args) {
        StaticClassObjectCreations obj = null;
        obj.doSomeThing();
        StaticClassObjectCreations.doSomeThing();
    }

}

