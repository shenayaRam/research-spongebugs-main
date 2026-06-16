package com.sorald;

public class C347286 {
    private C347286() {}

    public static void moveTo(char[][] tissue, int i, int j) {
        for (int k = 0; k < tissue.length; k++) {
            for (int l = 0; l < tissue[k].length; l++) {
                if (tissue[k][l] == ' ') {
                    tissue[k][l] = tissue[i][j];
                    tissue[i][j] = ' ';
                    return;
                }
            }
        }
    }
}


This solution introduces a private constructor, which hides the implicit public one in the `C347286` class. It then redefines the method to iterate over the tissue array and move all non-space characters (`' '`) from row `i` to column `j`.