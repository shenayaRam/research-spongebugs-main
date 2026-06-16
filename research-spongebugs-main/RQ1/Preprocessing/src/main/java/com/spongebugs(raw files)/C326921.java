package com.sorald;
public class C326921{
public static int[] tranzitie(int[] stare, int x, int y) {
    int[] copy = stare.clone();
    copy[x] = y;
    return copy;
}

}
