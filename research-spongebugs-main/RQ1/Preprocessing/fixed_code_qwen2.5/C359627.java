package com.sorald;

public class C359627{
    private int x;

    public static boolean isPrime (int x){
        for(int i=2;i<x;i++){
            if(x%i==0){
                return false;
            }
        }
        return true;
    }

    public C359627(){
        this.x = 2;
    }

}

public class C359627 {
    private int x;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }
}


This solution adds a default constructor to the `C359627` class, initializes the `x` field with 2, and provides getter and setter methods for `x`. The rest of the code remains unchanged.