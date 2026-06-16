package com.sorald;
public class C94083 {

    private int x;
    
    public C94083(int x) {
        this.x = x;
    }

    public static int compare(int x, int y) {
        return (x < y) ? -1 : ((x == y) ? 0 : 1);
    }
}