package com.sorald;
public class C307954{
boolean isValid(String numericString) {
    try {
        int number = Integer.parseInt(numericString);
        return number > 0 && number <= 9999;

    } catch (NumberFormatException e) {
        return false;
    }
}

}
