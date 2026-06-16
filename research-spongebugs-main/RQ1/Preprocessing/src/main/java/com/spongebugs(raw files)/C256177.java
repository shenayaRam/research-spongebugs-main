package com.sorald;
public class C256177{
    public static int Solve(long num) {

    int count = 1;

    while (num > 1) {
        num = (num & 1) == 0 ? num / 2 : 3 * num + 1;
        count++;
    }

    return count;
}

}
