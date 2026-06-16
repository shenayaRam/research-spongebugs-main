package com.sorald;

class C222820 {
    private C222820() {
        // Implementation not shown
    }

    // <end issue>
    public static String valueOf(Object obj) {
        return (obj == null) ? "null" : obj.toString();
    }
}