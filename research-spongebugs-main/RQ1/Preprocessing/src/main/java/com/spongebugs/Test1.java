package com.sorald;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

public class Test1 {
    public static void main(String[] args) {
        Test1 test1 = new Test1();
        List<Integer> list = new ArrayList<Integer>();
        list.add(56);
        list.add(5);
        list.add(90);
        list.add(12);
        list.add(234);
        list.add(90);
        test1.findTopN(list, 2);
        test1.findTopN(list, 4);
    }

    private void findTopN(List<Integer> list, int n) {
        TreeSet<Integer> sortedList = new TreeSet<Integer>(new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a > b ? 1 : -1;
            }
        });

        sortedList.addAll(list);

        Iterator<Integer> it = sortedList.descendingIterator();

        int index = 0;
        System.out.print("Top " + n + " elements : ");
        while (it.hasNext() && index < n) {
            System.out.print(it.next() + ", ");
            index++;
        }
        System.out.println();
    }
}

