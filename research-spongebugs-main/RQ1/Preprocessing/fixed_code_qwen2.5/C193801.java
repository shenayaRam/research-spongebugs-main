package com.sorald;

public class C193801 {
    // <end issue>

    public static int solution(int A, int B, int C) {
        int total = 0;
        int totalA = 0;
        int totalB = 0;
        int totalC = 0;

        //int max = Math.max(Math.max(A, B), C);
        double limit = Math.pow(2, 30);

        for (int i = 0; i <= limit; i++) {
            int no = A & i;
            if (no == A) {
                total++;
                totalA++;
                //continue;
            }
            no = B & i;
            if (no == B) {
                total++;
                totalB++;
                //continue;
            }
            no = C & i;
            if (no == C) {
                total++;
                totalC++;
                //continue;
            }
        }

        System.out.println("totalA: " + totalA + " totalB:  " + totalB + " totalC: " + totalC);
        return total;
    }
}