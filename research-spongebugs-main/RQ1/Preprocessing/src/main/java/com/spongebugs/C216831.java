package com.sorald;
public class C216831{
int fact(int n)
{
    int result;

    if(n==1)
        return 1;

    result = fact(n-1) * n;
    return result;
}

}
