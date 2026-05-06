package com.sorald;
public class C39193{
public static String asterisks(int n){
    return (n<=0)?"":asterisks(n-1)+"*";
}

}
