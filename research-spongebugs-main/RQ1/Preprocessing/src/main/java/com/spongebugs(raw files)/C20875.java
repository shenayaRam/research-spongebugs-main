package com.sorald;
public class C20875{
int recursionTest(int num) {
        if(num == 10){ //recursion exit condition
            return num;
        }
        return recursionTest(++num);
    }

}
