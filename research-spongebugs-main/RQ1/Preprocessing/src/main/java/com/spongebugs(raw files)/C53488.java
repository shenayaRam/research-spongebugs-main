package com.sorald;
public class C53488{
public static int recursion(String s, int result, int place) {
    result += place * Integer.parseInt(s.charAt(s.length() - 1) + "");
    if(s.length() == 1) {
        return result;
    }
    else {
        return recursion(s.substring(0, s.length() - 1), result, place * 10);
    }
}

}
