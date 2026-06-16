package com.sorald;
public class C380477{
private final static String VALM = "[79]9[0-9]{6}";
private final static String VALMM = "77[0-9]{6}";

boolean isMobileNumber(String number) {
    return number.matches(VALM) || number.matches(VALMM);
}

}
