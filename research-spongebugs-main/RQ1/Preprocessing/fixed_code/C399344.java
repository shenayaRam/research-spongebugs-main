package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
private C399344() {
    // Handle any necessary initialization here.
}

public class C399344 {
    public static boolean textIsPersian(String s) {
        for (int i = 0; i < Character.codePointCount(s, 0, s.length()); i++) {
            int c = s.codePointAt(i);
            if ((c >= 0x0600 && c <= 0x06FF) || (c >= 0xFB50 && c <= 0xFDFF) || (c >= 0xFE70 && c <= 0xFEFF))
                return true;
        }
        return false;
    }

}