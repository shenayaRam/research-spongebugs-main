package com.sorald;
public class C79467 {

    public static void printBin() {
        for (int i = 0; i < 256; i++) {
            int binary = decToBin(i, "");
            System.out.println(String.format("%08d", binary));
        }
    }

    private static int decToBin(int dec, String bin) {
        int quot = dec / 2;
        int remainder = dec % 2;
        if (quot == 0)
            return Integer.parseInt("" + remainder + bin);
        return decToBin(quot, "" + remainder + bin);
    }
}