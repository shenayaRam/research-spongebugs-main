package com.sorald;

public class C260718 {
    boolean numberValidation(String supposedNumber) {
        boolean flag = false;
        
        int x;
        // <end issue>
        try {
            x = Integer.parseInt(supposedNumber);
            // <end issue>
            flag = true;
        } catch(NumberFormatException ex) {
            flag = false;
        }
        return flag;
    }
}