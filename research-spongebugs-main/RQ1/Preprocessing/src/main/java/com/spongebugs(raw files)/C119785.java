package com.sorald;
public class C119785{
public static void main(String[] args) {
    int arr[] = {30, 45, 60, 65, 72, 78, 85, 87, 95};
    int res[] = new int[5];

    for (int num : arr) {
        int division = num / 10;
        switch (division) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                res[0]++;
                break;
            case 5:
            case 6:
            case 7:
                res[division - 4]++;
                break;
            case 8:
            case 9:
                res[4]++;
                break;
        }
    }
    for (int i = 0; i < res.length; i++) {
        if (i == 0) {
            System.out.println("Number at level R : " + res[0]);
        } else {
            System.out.println("Number at level " + i + " : " + res[i]);
        }
    }
}

}
