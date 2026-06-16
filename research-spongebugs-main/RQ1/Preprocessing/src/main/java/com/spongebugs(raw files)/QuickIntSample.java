package com.sorald;
public class QuickIntSample {

enum Modes {
    ONE(1),TWO(2),THREE(3); // you may choose more useful and readable names

    int code;
    private Modes(int code)  {
        this.code = code;
    }

    public static Modes fromCode(final int intCode) {
        for (final Modes mode : values()) {
            if (mode.code == intCode) {
                return mode;
            }
        }
        return null;
    }
} // -- END of enum


public static void main(String[] args) {

    int mode = 2;

    if( Modes.fromCode(mode) == Modes.TWO ) {
        System.out.println("got code 2");
    }

}

}

