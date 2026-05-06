package com.sorald;
public class C24452{
public String convertBinaryArrayToString(String binary[]) {
    StringBuilder ret = new StringBuilder(null);
    for (String i : binary) {
        ret.append((char) Byte.parseByte(i, 2));
    }
    return ret.toString();
}

}
