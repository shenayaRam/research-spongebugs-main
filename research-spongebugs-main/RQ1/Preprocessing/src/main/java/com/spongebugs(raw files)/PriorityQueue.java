package com.sorald;
public class PriorityQueue<E> {


    private E[] array;
    private int size;
    private int front;
    private int back;
    private int numOfElements = 0;
    private static int EMPTY = 0;


    public int insert(E input) {
        if (numOfElements + 1 <= size) {
            array[back] = input;
            back++;
            numOfElements++;

        }
        return 0;
    }
}

