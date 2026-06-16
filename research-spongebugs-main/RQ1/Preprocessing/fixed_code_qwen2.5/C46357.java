package com.sorald;

public class C46357 {
private String s;


public static String generateNumberSigns(int n) {

    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < n; i++) {
        sb.append("#");
    }
    return sb.toString();
}

}