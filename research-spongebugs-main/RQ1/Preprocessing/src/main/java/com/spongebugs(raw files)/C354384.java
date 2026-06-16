package com.sorald;
public class C354384{
public String shift(String string,int n){
    int nshift = string.length() < n ? n%string.length() : n ;
    String a = string.substring(0,nshift);
    return string.substring(nshift) + a ;
}

}
