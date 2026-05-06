package com.sorald;
public class C46357{
public static String generateNumberSigns(int n) {

    StringBuilder s = new StringBuilder("");
    for (int i = 0; i < n; i++) {
        s.append("#");
    }
    return s.toString();
}

}
