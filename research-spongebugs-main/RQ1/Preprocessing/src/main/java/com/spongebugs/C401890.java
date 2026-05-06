package com.sorald;
public class C401890{
public boolean prefixAgain(String str, int n) {
    if(str.substring(n).contains(str.substring(0, n))) return true;

    return false;
}

}
