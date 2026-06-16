package com.sorald;
public class CowSingleton {

    private static class SingletonHolder {
        private static CowSingleton unique;
    }

    private CowSingleton(){}

    public static CowSingleton getInstance(){
        return SingletonHolder.unique;
    }

    public String cowMoo(String str)
    {
        return str;
    }
}

