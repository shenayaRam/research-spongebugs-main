package com.sorald;
public class C396135{
public static int absolute(int a) {
    if (a >= 0) {
        return a;
    } else  {
        return (a ^ -1) + 1;
    }
}

}
