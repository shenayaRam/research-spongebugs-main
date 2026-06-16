package com.sorald;
class C191965 {
    // <start issue>
    private C191965() {
    }
    // <end issue>
    public static boolean isInteger(final String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch(NumberFormatException e) {
            return false;
        }
    }
}