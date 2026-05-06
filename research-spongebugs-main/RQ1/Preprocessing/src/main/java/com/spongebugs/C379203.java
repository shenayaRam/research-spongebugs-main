package com.sorald;
public class C379203{
public static int blackjack(int a, int b){
    int min = Math.min(a, b);
    int max = Math.max(a, b);
    if (max <= 21) {
        return max;
    } else {
        return min <= 21? min: 0;
    }
}

}
