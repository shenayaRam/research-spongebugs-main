package com.sorald;
public class C27359{
public enum Color {

    Blue(1), Red(2), Black(3);

    private int value;

    private Color(int value){
        this.value = value;
    }

    public boolean isCurrentColor(int value){
        return this.value == value;
    }
}

}
