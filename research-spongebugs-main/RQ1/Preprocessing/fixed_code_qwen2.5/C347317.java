package com.sorald;

public class C347317 {

public static void moveTo(char[][] tissue, int i, int j) {
    char temp = tissue[i][j];

    for(int k = 0; k < tissue.length; k++) {
        for(int l = 0; l < tissue[k].length; l++) {
            if(tissue[k][l] == ' ') {
                tissue[i][j] = tissue[k][l];
                tissue[k][l] = temp;
                return;
            }
        }
    }

    if(i >= 0 && i < tissue.length && j >= 0 && j < tissue[0].length) {
        tissue[i][j] = temp;
    }
}