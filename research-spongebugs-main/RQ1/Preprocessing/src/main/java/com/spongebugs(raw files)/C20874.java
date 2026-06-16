package com.sorald;
public class C20874{
private static int recursionTest(int num){
    if(num < 10){
        return recursionTest(num + 1);
    }

    return num;
}

}
