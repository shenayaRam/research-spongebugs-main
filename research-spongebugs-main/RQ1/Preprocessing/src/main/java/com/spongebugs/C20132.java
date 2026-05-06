package com.sorald;
public class C20132{
public static int average(int... numbers)
{
    int total = 0;
    for (int x : numbers) {
        total += x;

    }
    return total / numbers.length;
}

}
