package com.sorald;
public class C338145{
public static void main(String[] args) {
    System.out.printf("%d = %s%n", -9, Integer.toBinaryString(-9));
    System.out.printf("%d = %s%n", -9 >>> 1,Integer.toBinaryString(-9 >>> 1));
    System.out.printf("%d = %s%n", -9 >> 1, Integer.toBinaryString(-9 >> 1));
}

}
