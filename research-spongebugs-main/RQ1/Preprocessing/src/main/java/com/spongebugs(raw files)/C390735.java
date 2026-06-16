package com.sorald;
public class C390735{
public static int add(int x) {
    return x == 0 ? 0 : (x + add(x-1));
}

}
