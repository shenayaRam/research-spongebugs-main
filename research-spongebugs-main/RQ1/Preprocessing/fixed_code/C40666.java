package com.sorald;

public class C40666 {

    private C40666() {}

    public static Integer power5(Integer number) {
        if (number == 0) {
            return 1;
        } 
        else {
            return 2 * power5(number - 1)+ power5(number - 1);
        }
    }

}