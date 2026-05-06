package com.sorald;
public class C400334{
public static boolean isLambda(Object obj) {
    return obj.getClass().toString().contains("$$Lambda$");
}

}
