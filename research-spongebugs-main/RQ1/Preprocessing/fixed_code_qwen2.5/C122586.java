package com.sorald;

public class C122586 {
    public String format(String input, int formatsize) {

        String formattedNumberString = "";
        int len = input.length();

        if (len < formatsize)
            return input;

        if (formatsize < 2) {
            System.out.println("Opppps");
            return "";
        }

        for (int i = 0; i < len; i += formatsize) {
            if (i < formatsize) {
                formattedNumberString = input.substring(input.length()
                    - formatsize - 1, input.length() - 1);
            } else {

                if (len - i <= formatsize) {
                    formattedNumberString = input + "." + formattedNumberString;
// <end issue>
                } else {
                    formattedNumberString = input.substring(input.length()
                            - formatsize - 1, input.length() - 1)
                            + "." + formattedNumberString;
                }
            }

            if (input.length() >= formatsize)
                input = input.substring(0, len - i - formatsize);
        }

        return formattedNumberString;
    }
}