package com.sorald;
public class C20876{
private static int recursionTest(int num){
   while(num < 10){
        recursionTest(++num);
        if(num < 10){
            break;
        }
    }
    return num;
}

}
