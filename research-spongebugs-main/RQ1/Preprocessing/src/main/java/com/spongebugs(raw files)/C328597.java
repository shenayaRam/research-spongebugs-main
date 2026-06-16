package com.sorald;
public class C328597{
public static Boolean isValid(String s) {
    s = s.replaceAll("\\s", "");
    if (s.isEmpty()) {
        return false;
    } 
    else {
        return true;
    }
}

}
