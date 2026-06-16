package com.sorald;
public class C248259{
public enum Operation {
    ADD("+") {
        public double apply(double a, double b) {
            return a + b;
        }
    },
    SUBTRACT("-") {
        public double apply(double a, double b) {
            return a - b;
        }
    };

    private String operationChar;

    private Operation(String s) {
        this.operationChar = s;
    }

    public static Operation getOperation(String s) {
    for (Operation o : Operation.values()) {
            if (o.operationChar.equals(s))
                return o;
        }
        return null;
    }

    public abstract double apply(double a, double b);
}

}
