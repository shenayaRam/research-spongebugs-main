package com.sorald;
public class C330978{
private static void printStrings(String str, int num) {
    for (int i = 0; i < num; i++) {
        System.out.print(str + (i == num - 1 ? "" : " "));
    }
}

}
