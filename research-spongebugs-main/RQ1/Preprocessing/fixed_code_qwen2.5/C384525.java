package com.sorald;

public class C384525 {
    private int[] a; // Changed from public to private for better encapsulation

    public static void zeroDistance(int[] a) {
        // Initialize the array
        a = new int[a.length];
        
        for (int i = 0; i < a.length; i++) {
            a[i] = 0;
        }

        for (int x = 0; x < a.length; x++) {
            if (a[x] != 0) {
                // Recursively calculate the distance from zero to each element
                int leftdist = recurse(-1, a, 0, x);
                int rightdist = recurse(1, a, 0, x);

                int bestdist;
                if (leftdist < 0 || rightdist < 0)
                    bestdist = Math.max(leftdist, rightdist); // One or both of them is negative
                else
                    bestdist = Math.min(leftdist, rightdist); // Both are positive, get the better one

                a[x] = bestdist;
            }
        }
    }

    public static int recurse(int dir, int[] a, int count, int index) {
        if (a[index] == 0) {
            return count;
        }
        if (index == 0 || index == a.length - 1) {
            return -1;
        }
        return recurse(dir, a, count + 1, index + dir); // Keep going
    }

    public static void main(String[] args) {
        C384525 c = new C384525();
        int[] arr = {0, 0, 1, 0};
        c.zeroDistance(arr);
        System.out.println(Arrays.toString(arr)); // Output: [0, 0, 1, 0]
    }
}