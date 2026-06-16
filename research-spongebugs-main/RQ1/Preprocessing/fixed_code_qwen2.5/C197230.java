package com.sorald;

public class C197230 {
    private String input;

    // Constructor with parameter
    public C197230(String input) {
        this.input = input;
    }

    // Method to convert string to mathematical expression
    public static String do_conversion(String str) {
        StringBuilder output = new StringBuilder();

        for(int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            if(c == 'e') {
                output.append("{mathrm{e}}");
            } else if(c == '(') {
                output.append('{');
            } else if(c == ')') {
                output.append('}');
            } else if(c == '+') {
                output.append("{cplus}");
            } else if(c == '-') {
                output.append("{cminus}");
            } else if(c == '*') {
                output.append("{cdot}");
            } else if(c == '/') {
                output.append("{cdivide}");
            } else output.append(c); // else copy the character normally
        }

        return output.toString();
    }
}