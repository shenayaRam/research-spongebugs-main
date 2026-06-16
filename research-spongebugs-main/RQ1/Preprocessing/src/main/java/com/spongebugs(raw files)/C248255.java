package com.sorald;
public class C248255{
public enum Operation {

    ADD {/*...*/};

    // ...

    public static Operation forSymbol(String symbol) {
        switch(symbol) {
        case "+":
            return ADD;
        //...
        default:
            throw new IllegalArgumentException("Unsupported symbol: " + symbol);
        }
    }
}

}
