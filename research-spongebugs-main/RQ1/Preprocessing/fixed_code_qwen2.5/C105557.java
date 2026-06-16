package com.sorald;
import java.util.Arrays;

public class C105557 {

    // <start issue>
        throw new IllegalStateException("Cannot instantiate a public constructor");
    }

    // <end issue>
   public static String binaryToHex(String bin) {
       return String.format("%21X", Long.parseLong(bin,2));
   }
}