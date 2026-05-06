package com.sorald;
public class C398251{
public int solution(int X, int Y, int D) {
    // write your code in C# 6.0 with .NET 4.5 (Mono)
    double divAll = (Y-X) / (D * 1.0);
    double finalRes = (Y-X) % (D * 1.0) > 0 ? (divAll + 1) : divAll;

    return (int) finalRes;
}

}
