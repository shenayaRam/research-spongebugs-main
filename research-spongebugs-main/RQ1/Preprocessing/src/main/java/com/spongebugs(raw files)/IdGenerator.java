package com.sorald;
public class IdGenerator {
    private  static IdGenerator instance;
    private int id = 0;
    private IdGenerator(){}
    private static IdGenerator getInstance() {
        synchronized(IdGenerator.class) {
           if (instance == null) {
                instance = new IdGenerator();
           }
           return instance;
        }
    }

    public int nextId() {
        return id++;
    }
}

