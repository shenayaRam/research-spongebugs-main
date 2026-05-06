package com.sorald;
public class C354381{
public String foo(String s, int n) {
    String s2 = s.substring(0, n);
    s = s.substring(n) + s2;
    return s;
}

}
