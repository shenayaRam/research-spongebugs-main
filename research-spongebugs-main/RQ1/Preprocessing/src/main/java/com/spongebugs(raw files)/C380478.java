package com.sorald;
public class C380478{
private final static String VALM = "77[0-9]{6}|79[0-9]{6}|99[0-9]{6}";

boolean isMobileNumber(String number) {
    return number.matches(VALM);
}

}
