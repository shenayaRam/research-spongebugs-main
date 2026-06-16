package com.sorald;
public class C352839{
public static double recursiveUse(int n2) {

    if (n2 == 1)
        return 0.;
    return 1 / (double) n2 + recursiveUse(n2 - 1);
}

}
