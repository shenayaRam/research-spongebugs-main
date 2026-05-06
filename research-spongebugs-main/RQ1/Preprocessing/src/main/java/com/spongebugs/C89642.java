package com.sorald;
public class C89642{
public static void checkPosCardNoAndMask(String cardNo) {
    int n = 1;
    char c1 = cardNo.charAt(0);
    for (int i = 1, len = cardNo.length(); i < len && n < 13; i++) {
        char c2 = cardNo.charAt(i);
        if (c2 >= '1' && c2 <= '9' && (c2 - c1 == 1 || c2 == '1' && c1 == '9')) {
            n++;
        } else {
            n = 0;
        }
        c1 = c2;
    }
    if (n == 13) {
        System.out.println("Consecutive found!!");
    } else {
        System.out.println("Consecutive not found!!");
    }
}

}
