package com.sorald;
import java.util.ArrayList;
import java.util.List;

public class C317880 {

    // Hide the implicit public one (CODE_SMELL, major)
    private C317880() {
        throw new UnsupportedOperationException("This constructor is not meant to be called.");
    }

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            numbers.add(i);
        }
        System.out.println(numbers); // Print the list
    }
}