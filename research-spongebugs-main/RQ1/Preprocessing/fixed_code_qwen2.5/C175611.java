package com.sorald;

import java.util.*;

class C175611 {
    private C175611() {
        throw new UnsupportedOperationException("Cannot instantiate an instance");
    }

    public static int InstanceVariable = 0;

    // <end issue>

    public static void main(String[] args) {
        C175611 c175611 = new C175611();
        System.out.println(InstanceVariable);
    }
}