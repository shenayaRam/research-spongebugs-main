package com.sorald;
public class C42673 {
    private C42673() {
        // Hide implicit public constructor
    }
    
    public static void recursiveLoop(int N, int level, int a) {
        if (level < 0)
            return;
        for (int i = a; i < N; i++) {
            System.out.println("Level is : " + level + " i: " + i );
            recursiveLoop(N, level - 1, i + 1);
        }
    }
}