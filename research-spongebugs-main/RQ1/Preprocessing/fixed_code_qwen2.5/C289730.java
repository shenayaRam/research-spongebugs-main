package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class C289730 {
    // <end issue>

    public static int count = 0;

    // <end issue>

    public static void run1() {
        count = 0;
        long r1 = getNum1();
        long r2 = getNum2(); // it is called in any case, so count = 1
        if (r1 == 1L && r2 == 0L) { /* if r1 = 1 and r2 = 0 then print "blah"
                                   if r1 = 0 then r2 is not checked! (lazy evaluation) */
            System.out.println("blah");
        }
        System.out.println(count); // always print 1 (count = 1)
    }

    public static void run2() {
        count = 0;
        if (getNum1() == 1L && getNum2() == 0L) { /* if getNum1() = 1 and getNum2() = 0 then print "blah"
                                                 if getNum1() = 0 then getNum2() is not checked, so count = 0! */
            System.out.println("blah");
        }
        System.out.println(count); // depends on the getNum1() result
    }

    // return 0 or 1 depending on milliseconds of the current time is even or odd
    public static long getNum1() {
        return System.currentTimeMillis() % 2L;
    }

    // same as getNum1() and addition set count to 1
    public static long getNum2() {
        count = 1;
        return System.currentTimeMillis() % 2L;
    }
}