package com.sorald;
public class C198593{
public static void main(String[] args) {
        byte b1 = (byte) 0x96;
        int i1 = b1 & 0xFF;
        System.out.println(Integer.toBinaryString(i1));
        byte b2 = (byte) (b1 << 1);
        int i2 = b2 & 0xFF;
        System.out.println(Integer.toBinaryString(i2));
            System.out.println(Integer.toBinaryString(i1 & i2));
    }

}
