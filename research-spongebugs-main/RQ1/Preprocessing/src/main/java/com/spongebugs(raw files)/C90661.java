package com.sorald;
public class C90661{
void run()
{       
    int[] arr = {1, 2, 3, 4, 5};
    twiddle(arr);
    for (int i : arr)
    {
        System.out.println(i);
    }
}

static void twiddle(int[] toBeTwiddled)
{
    toBeTwiddled[2] = 10;
}

}
