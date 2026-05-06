package com.sorald;
public class C395957{
public int solution(int X, int Y, int D) {
    int diff = Y - X;
    int count = diff / D;
    if (diff % D > 0) {
        count++;
    }
    return count;
}

}
