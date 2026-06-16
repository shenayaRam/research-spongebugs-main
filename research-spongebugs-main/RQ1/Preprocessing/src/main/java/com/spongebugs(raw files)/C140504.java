package com.sorald;
public class C140504{
enum Animals {
    DOG(0), CAT(1), MOUSE(2);
    int value;

    private Animals(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }
}

}
