package com.sorald;

public class C387272 {
    private long getIdentifier(int idx1, int idx2) {
        int low = idx1 > idx2 ? idx2 : idx1;
        int high = idx1 > idx2 ? idx1 : idx2;
        return (15 - low) * low / 2 + high;
    }
}