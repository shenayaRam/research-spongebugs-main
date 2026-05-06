package com.sorald;
public class C206938{
static int count(char c) {
    for (int i=0x33; i<0x40; i++){
        if (c == i)
            return i;
    }

    return -1;
}

}
