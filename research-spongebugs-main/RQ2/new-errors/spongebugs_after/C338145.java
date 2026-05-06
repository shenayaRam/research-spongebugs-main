package com.sorald;
public class C338145{

    private static final String D_S_N = "%d = %s%n";

public static void main(String[] args) {
    System.out.printf(D_S_N, -9, Integer.toBinaryString(-9));
    System.out.printf(D_S_N, -9 >>> 1,Integer.toBinaryString(-9 >>> 1));
    System.out.printf(D_S_N, -9 >> 1, Integer.toBinaryString(-9 >> 1));
}

}
