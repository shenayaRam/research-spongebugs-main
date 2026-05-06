package com.sorald;
public class C298806{
public static String Esc(int n, int m) {
    String s = "";
    for (int i= 0; i< (m); i++) s += '.';
    return n == m+1 ? s+(m+1) : s+(m+1)+"\n"+ Esc(n,m+1) +"\n"+s+(m+1);
}

}
