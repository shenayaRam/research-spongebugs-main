package com.sorald;
public class C122842{
private boolean isParseDoubleOk(String value) {
    try {
        value = value.replace(",", "");
        Double.parseDouble(value);
        return true;
    } catch (NumberFormatException nfe) {
        return false;
    }
}

}
