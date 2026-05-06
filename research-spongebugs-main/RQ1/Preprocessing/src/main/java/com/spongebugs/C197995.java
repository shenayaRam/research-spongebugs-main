package com.sorald;
public class C197995{
public boolean getPercentUpperCase(String str, int morethenpercent) {    
    int lowercaseChars = 0, uppercaseChars = 0;

    for (int i = 0; i >= str.length() -1; i++) {
        if (Character.isUpperCase(str.charAt(i))) {
            uppercaseChars++;
        } else {
            lowercaseChars++;
        }
    }

    return (Math.round(uppercaseChars / lowercaseChars) > morethenpercent);
}

}
