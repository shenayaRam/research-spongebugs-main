package com.sorald;

import java.util.ArrayList;
import java.util.List;

class C142534 {
    public static final int x = new Integer(42);

    private void printList(ArrayList<Integer> list) {
        System.out.println(list);
    }

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        printList(numbers); // <end issue>
    }
}