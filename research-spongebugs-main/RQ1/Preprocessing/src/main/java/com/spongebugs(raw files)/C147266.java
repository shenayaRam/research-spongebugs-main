package com.sorald;
public class C147266{
public int GetRandom()
{
    double random = Math.random() * 100 + 1;
    int num = (int)random;

    if(num <= 10)
        return 4;

    return 2;
}

}
