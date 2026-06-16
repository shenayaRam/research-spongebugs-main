package com.sorald;

import java.util.Arrays;

public class C328097 {
    private C328097() {}

    public static long BYTE_MASK = (1L << Byte.SIZE) - 1;

    public static long SHORT_MASK = (1L << Short.SIZE) - 1;

    public static long INT_MASK   = (1L << Integer.SIZE) - 1;

    public static long DATACENTER_SHIFT = Integer.SIZE + Byte.SIZE + Short.SIZE;
}