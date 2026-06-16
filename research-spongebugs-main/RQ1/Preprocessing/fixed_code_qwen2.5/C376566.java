package com.sorald;
// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C376566 {
    private final int value;

    public C376566(int value) {
        this.value = value;
    }

    public static String fromDecToHex(String clientInput) {
        int result = Integer.parseInt(clientInput, 10);
        return Integer.toString(result, 16);
    }
}