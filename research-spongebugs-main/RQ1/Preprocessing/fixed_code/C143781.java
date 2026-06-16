package com.sorald;

public class C143781 {
    public int compare(String o1, String o2) {
        if (o1.equals(o2)) return 0;
        
        if (o1.equals("XX")) return -1;
        
        return (o2.equals("XX")) ? 1 : o1.compareTo(o2);
    }
}