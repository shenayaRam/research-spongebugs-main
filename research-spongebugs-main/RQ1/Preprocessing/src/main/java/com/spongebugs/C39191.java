package com.sorald;
public class C39191{
public static String asterisks(int n){
    return (n==1)?"*":asterisks(n-1)+"*";
}

}
