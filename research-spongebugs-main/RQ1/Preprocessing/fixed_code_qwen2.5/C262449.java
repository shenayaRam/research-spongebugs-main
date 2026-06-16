package com.sorald;

private C262449() {
}

public class C262449 {
    // <end issue>

    public static int vc(String s) {
        if(s.length() - 1 < 0) return 0;
        return ((("aeiou".indexOf((s.charAt(s.length()-1)+"").toLowerCase()) >= 0 ? 1 : 0))  
            + vc((s = s.substring(0,s.length()-1))));
    }
}