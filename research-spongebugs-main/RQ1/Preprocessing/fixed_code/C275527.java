package com.sorald;

import java.util.Arrays;
import java.util.List;

class C275527 {
// <end issue>
public static void printArray(String id) {
    System.out.println("Array " + id + ": content of Array" + id);
}

public class Main {
    public static void main(String[] args) {
        List<String> myList = Arrays.asList("apple", "banana", "cherry");
        for (String fruit : myList) {
            printArray(fruit);
        }
    }
}