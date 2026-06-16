package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C322572{
//(widening, exact) -> lowest priority: widening
public static void overloadResolve(long i,int j){
}
//(exact, autoboxing) -> lowest priority: autoboxing
public static void overloadResolve(int i,Integer o){   
}