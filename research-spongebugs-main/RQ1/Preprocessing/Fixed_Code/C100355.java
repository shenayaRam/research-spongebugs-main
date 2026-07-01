package com.sorald;

public class C100355 {

    private C100355() {
    }

    private static int getSumOfIntegersInString(String string) {
        String[] stringArray = string.split(" ");
        int sum = 0;
        int temp = 0;
        for (int i = 0; i < stringArray.length; i++) {
            try {
                temp = Integer.parseInt(stringArray[i]);
                sum += temp;
            } catch (Exception e) {
                /*ignore*/
            }
        }
        return sum;
    }
}