package com.sorald;
public class C221407{
boolean isDecimal(String str) {
    try {
        Double.parseDouble(str);
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
}

}
