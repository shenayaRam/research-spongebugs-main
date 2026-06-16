package com.sorald;
import java.util.stream.Collectors;

public class C281993 {
    public static String toOutput(int n) {

        String input = String.valueOf(n + 1);

        // create input character array and output character array of one more in size
        char[] inputChars = input.toCharArray();
        char[] outputChars = new char[inputChars.length + 1];

        boolean extra = false; //carry forward

        // traverse input array from last position to first position
        for (int i = inputChars.length - 1; i >= 0; i--) {
            // for all other positions except last position check whether number is changed
            // (i.e. apart from 4 or 7), 
            // change all higher digits in output array to 4
            if ((i + 1) < inputChars.length) {
                if (inputChars[i] != '4' && inputChars[i] != '7') {
                    for (int j = i + 1; j < inputChars.length; j++) {
                        outputChars[j + 1] = '4';
                    }
                }
            }

            // if extra is true that means it is carry forward
            if (extra == true) {
                inputChars[i] = (char) ((int) inputChars[i] + 1);
            }

            // if input digit is less than equal to 4 output digit is 4 , extra is false
            if (inputChars[i] <= '4') {
                outputChars[i + 1] = '4';
                extra = false;

            } 
            // if input digit is between 4 to 7 output digit is 7 , extra is false
            else if (inputChars[i] <= '7') {
                outputChars[i + 1] = '7';
                extra = false;

            } 
            // if input digit is more than 7 output digit is 4 , extra is true 
            else {
                outputChars[i + 1] = '4';
                extra = true;
            }

        }

        // if carry forward is true, make extra digit to 4 otherwise it is not required
        if (extra == true) {
            outputChars[0] = '4';

        } else {
            outputChars[0] = ' ';
        }

        return new String(outputChars).trim();
    }
}