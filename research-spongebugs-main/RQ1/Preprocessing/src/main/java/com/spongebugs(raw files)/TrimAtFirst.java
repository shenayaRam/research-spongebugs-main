package com.sorald;


public class TrimAtFirst {

    public static void main(String[] args) {
        System.out.println(trimAtFirst("      \n   \r   \t  You need to trim only before spaces!    "));
    }

    private static String trimAtFirst(String string) {

        int start = 0;
        int len = string.length();

        for (; start < len; start++) {
            char ch = string.charAt(start);
            if (ch != ' ') {
                if (!(ch == '\n' || ch == '\t' || ch == '\r')) {    // include others- I am not sure if more. Also, you can customize based on your needs!
                    break;
                }
            }
        }

        return string.substring(start, len);
    }

}

