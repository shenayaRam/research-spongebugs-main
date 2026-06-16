package com.sorald;

public class PriorityQueue<E> {

    private E[] array;
    private int size;
    private int front = 0;
    private int back;
    private int numOfElements = 0;
    private static final int EMPTY = -1; // This can be a constant or variable that represents an invalid value

    public int insert(E input) {
        if (numOfElements + 1 <= size) {
            array[back] = input;
            back++;
            numOfElements++;

        }
        return 0;
    }
}