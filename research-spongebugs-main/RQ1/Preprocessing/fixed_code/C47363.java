package com.sorald;

private C47363(String one, String two) {
    this.one = one;
    this.two = two;
}

public class C47363 {
    static public int indexOfDiff(String one, String two) {
        if(one!=null && two!=null) { 
            if(one==null || two==null) { 
                return 0;            
                }
            else {
                int ln=(one.length()<two.length() ? one.length() : two.length());
                for(int xa=0; xa<ln; xa++) {
                    if(one.charAt(xa)!=two.charAt(xa)) { return xa; }
                }
                if(one.length()!=two.length()) {
                    return ln;
                }
            }
        }
    return -1;
    }

}