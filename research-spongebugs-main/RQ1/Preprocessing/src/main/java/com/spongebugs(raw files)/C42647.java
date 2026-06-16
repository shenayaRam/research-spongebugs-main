package com.sorald;
public class C42647{
public static void m(int i, int j)
{
    if (i > j)
        return;
    else
        m(i + 1, j);
}

}
