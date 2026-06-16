package com.sorald;

public class C317816 {
    private C317816() {
        // Hide the implicit public one. (CODE_SMELL, major)
    }

    public static String delSpaces(String str) {
        int space = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ') {
                sb.append(str.charAt(i));  // Add character
                space = 0;
            } else {
                space++;
                if (space == 1) {       // Add 1st space
                    sb.append(" ");
                }
            }
        }
// Remove this "String" constructor (CODE_SMELL, major)
        return new String(sb.toString());
    }

}