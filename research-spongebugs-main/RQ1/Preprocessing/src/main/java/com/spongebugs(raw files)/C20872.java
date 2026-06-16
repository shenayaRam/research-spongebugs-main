package com.sorald;
public class C20872{
private static int recursionTest(int num){
    if (num < 10){
        return recursionTest(++num); 
    }
    return num;
}

}
