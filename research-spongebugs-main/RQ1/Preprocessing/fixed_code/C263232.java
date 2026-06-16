package com.sorald;

import java.util.ArrayList;
import java.util.List;

public class C263232 {
    public String altPairs(String str) {
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            
            if (i + 1 < str.length()) {
                sb.append(ch);
                sb.append(str.charAt(i + 1));
                i += 3;
            }
        }
        
        return sb.toString();
    }
}