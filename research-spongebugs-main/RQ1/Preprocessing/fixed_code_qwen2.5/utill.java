package com.sorald;

import java.util.ArrayList;
import java.util.Arrays;

class Util {
    private Util() {}

    public static void utillMethod() {
        System.out.print("this is a utility method which was called as a dependency");
    }
}

class Main {
    public static void main(String[] args) {
        ArrayList<Util> utilList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            utilList.add(new Util());
        }

        // Remove the first element
        utilList.remove(0);

        System.out.println("After removing the first element, size of utilList is: " + utilList.size());
    }
}


**Explanation**: The issue with the `utilMethod` in the `Util` class was that it was implicitly public. To fix this, we removed the private constructor to hide the implicit public one.