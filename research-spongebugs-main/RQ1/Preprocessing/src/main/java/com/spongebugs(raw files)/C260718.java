package com.sorald;
public class C260718{
boolean numberValidation(String supposedNumber) {
    boolean flag = false;
    int x;
    try {
        x = Integer.parseInt(supposedNumber);
        flag = true;
    } catch(NumberFormatException ex) {
        flag = false;
    }
    return flag;
}

}
