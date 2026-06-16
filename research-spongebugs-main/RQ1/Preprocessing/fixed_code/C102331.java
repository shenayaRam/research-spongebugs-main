package com.sorald;
class C102331 {
    // <end issue>
    public static String stringReversal(String s) {
        StringBuffer reverseString = new StringBuffer();

        // reverse the string
        for (int i = s.length() - 1; i > -1; i--) {
            reverseString.append(s.charAt(i));
        }

        return reverseString.toString();
    }
}

/* using the reverse() method in the StringBuffer class
   instead of reversing the string through iterations */
public static String stringReversal2(String s) {
    return new StringBuffer(s).reverse().toString();
}