package com.sorald;
public class C218217{
public byte [] reverseKey(byte[] key)
{
    byte[] reverse = new byte[key.length];
    for(int i = 0; i < 256; i++)
    {
        reverse[key[i] + 128] = (byte)i; //makes sure to account for negative values.
    }

    return reverse;
}

}
