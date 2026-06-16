package com.sorald;

public class C301773 {
    public static void main(String[] args) {
        String inp = "_HTML_1__BODY_1__FORM_1__INPUT_3_";

        StringBuilder sb = new StringBuilder();
        int state = 0;
        for (int i = 0; i < inp.length(); i++) {
            if (inp.charAt(i) == '_') {
                switch (state) {
                    case 0:
                        sb.append("/");
                        break;
                    case 1:
                        sb.append("[");
                        break;
                    case 2:
                        sb.append("]");
                        break;
                    default:
                        throw new RuntimeException();
                }
                // Next state
                state = (state + 1) % 3;
            } else {
                sb.append(inp.charAt(i));
            }
        }

        System.out.println(sb.toString());
        // Returns "/HTML[1]/BODY[1]/FORM[1]/INPUT[3]"
    }
}