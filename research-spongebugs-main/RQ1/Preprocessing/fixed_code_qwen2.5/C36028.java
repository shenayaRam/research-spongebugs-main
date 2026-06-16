package com.sorald;

public class C36028 {
    // Private constructor to prevent instantiation from outside
    private C36028() {
        System.out.println("  Location\tData");
        for (int i = 0; i < array.length; i++) {
            System.out.println("  " + i + "\t\t" + array[i]);
        }
    }

    static void data() {
        int array[] = {1, 5, 6};
        int alength = array.length;
        C36028 myObject = new C36028(); // Create an instance of C36028
        System.out.println("  Location\tData");
        for (int i = 0; i < alength; i++) {
            System.out.println("  " + i + "\t\t" + myObject.array[i]); // Access the private field through myObject
        }
    }

}