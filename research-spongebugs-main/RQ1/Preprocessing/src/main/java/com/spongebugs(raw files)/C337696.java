package com.sorald;
public class C337696{
int solution(int X, int Y, int D) {
        // write your code in C90
        int r=0;

        if(Y>X)
        {   
            r=(Y-X)/D;
            if((X+(r*D)) < Y) r++;
        }

        return r;
    }

}
