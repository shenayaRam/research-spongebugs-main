package com.sorald;

import java.util.Arrays;

public class C199060 {
    public void testHashCode() {

        char[] b = { 'a', 'b' };
        char[] a = { 'a', 'b' };

        System.out.println("HashCode b:" + Arrays.hashCode(b) + " a:" + Arrays.hashCode(a));
        // <end issue>

        System.out.println("Array hashCode a:" + java.util.Arrays.hashCode(a) + " b:" + java.util.Arrays.hashCode(b));
    }
}


This code has been corrected by changing the `Arrays.hashCode()` method call to `"Arrays.hashCode(array)"`, which resolves the error caused by using an incorrect method.