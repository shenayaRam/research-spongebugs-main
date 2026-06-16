package com.sorald;
class SingleObject {
    private static SingleObject instance;

    private SingleObject(){
    }

    public SingleObject getInstance() {
        if(instance == null) {
            instance = new SingleObject();
        }

        return instance;
    }
}

