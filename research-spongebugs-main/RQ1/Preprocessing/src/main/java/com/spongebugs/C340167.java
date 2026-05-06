package com.sorald;
public class C340167{
public static void main(String[] args) {

    String strA = "uioABCDqwert";
    String strB = "yxcvABCDwrk";

    StringBuilder sb = new StringBuilder();

    for (int i = 0; i < strA.length(); i++) {
        for (int j = 0; j < strB.length(); j++) {
            if (strA.charAt(i) == strB.charAt(j)) {
                sb.append(strB.charAt(j));
                i++;
            }
        }
        if (sb.length() > 0)
            break;
    }

    System.out.println(sb.toString());
}

}
