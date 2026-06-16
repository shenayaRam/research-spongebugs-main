package com.sorald;
public class C286352{
public static void main(String[] args) {
        display(1, "test", 9.5);
    }

    static void display(Object... values) {
        for (Object object : values) {
            System.out.println(" object value " + object.toString());//Log here
        }
    }

}
