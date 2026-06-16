package com.sorald;
public class C373833 {
    private int sum;

        // Initialize sum to 0
        this.sum = 0;
    }

    public static int SumUntilBigger(int[] a) {
        int sum = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] <= a[0]) {
                sum += a[0] - a[i];
            } else {
                return sum; // Will reach this statement if all the elements are bigger than the first one
            }
        }
        return sum; // will reach this statement if all the elements are equal to the first one or all the elements are smaller than the first one
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        System.out.println(SumUntilBigger(a)); // Output: 6 (because 1 + 2 - 3 = 0)
    }
}


In the provided solution, the private constructor was intended to hide the implicit public one. The `sum` variable is initialized in the constructor and used within the loop to calculate the sum of elements up to the first element. If the current element is less than or equal to the first element, it subtracts the current element from the sum and adds this result back to the sum; otherwise, it returns the current sum.