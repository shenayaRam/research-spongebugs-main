package com.sorald;
public class C373647{
public static void replace(char[][] arr, char target, char replacment) {
    for (int i = 0; i< arr.length; i++) {
        for (int j = 0; j< arr[i].length; j++) {
            if (arr[i][j] == target) {
                arr[i][j] = replacment;
            }
        }
    }
}

}
