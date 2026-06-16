package com.sorald;
public class C298805{
public static String Esc(int n, int m){
    m = m + 1;
    String s = "";
    for ( int i= 0; i< (m-1); i++ ) s += '.';
    if (n == m) return s + m;
    return s + m + "\n" + Esc(n,m) + "\n" + s + m;
}

}
