package com.sorald;
public class C55977{
void PrintCount(String content)
{
    int[] histogram = new int[10];
    for (int i=0; i<10; i++)
        histogram[i] = 0;

    for (char c : content.toCharArray())
    {
        if ('0' <= c && c <= '9')
            histogram[c-'0']++;
    }

    for (int i=0; i<10; i++)
        System.out.println(i+"'s:"+histogram[i]);
}

}
