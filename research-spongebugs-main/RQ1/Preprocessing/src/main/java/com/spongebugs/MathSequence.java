package com.sorald;
import java.util.LinkedList;
import java.util.List;

public class MathSequence {

    private interface MathOperation {
        double operate(double value);
    }

    private class AddOperation implements MathOperation {

        private double operand;

        public AddOperation(double operand) {
            this.operand = operand;
        }

        public double operate(double value) {
            return value + operand;
        }
    }

    private class SubtractOperation implements MathOperation {

        private double operand;

        public SubtractOperation(double operand) {
            this.operand = operand;
        }

        public double operate(double value) {
            return value - operand;
        }
    }

    private class MultiplyOperation implements MathOperation {

        private double operand;

        public MultiplyOperation(double operand) {
            this.operand = operand;
        }

        public double operate(double value) {
            return value * operand;
        }
    }

    private class DivideOperation implements MathOperation {

        private double operand;

        public DivideOperation(double operand) {
            this.operand = operand;
        }

        public double operate(double value) {
            return value / operand;
        }   
    }

    private List<MathOperation> operations;

    public MathSequence() {
        operations = new LinkedList<MathOperation>();
    }

    public void appendAddOperation(double operand) {
        operations.add(new AddOperation(operand));
    }

    public void appendSubtractOperation(double operand) {
        operations.add(new SubtractOperation(operand));
    }

    public void appendMultiplyOperation(double operand) {
        operations.add(new MultiplyOperation(operand));
    }

    public void appendDivideOperation(double operand) {
        operations.add(new DivideOperation(operand));
    }

    public void clearOperations() {
        operations.clear();
    }

    public double process(double value) {
        for(MathOperation operation : operations) {
            value = operation.operate(value);
        }

        return value;
    }
}

