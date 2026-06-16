package com.sorald;

public class C259183 {
    // Ensure private and package-private fields are not accessible from outside the class.
    private int[] array;

    public void swap(int[] num, int i, int j) {
        int temp = num[i];
        num[i] = num[j];
        num[j] = temp;
    }

    // Example usage of the swap method.
    public static void main(String[] args) {
        int[] numbers = {5, 10, 15};
        C259183 myObject = new C259183();
        myObject.swap(numbers, 1, 2);
        for (int num : numbers) {
            System.out.println(num);
        }
    }
}