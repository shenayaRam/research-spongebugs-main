package com.sorald;

public class C281629 {
    // <end issue>

    private static String toOutput(int a) {
        String s = Integer.toString(a);
        StringBuilder sb = new StringBuilder();
        if (Integer.valueOf(s.charAt(0)) > 7) {
            for(int i=0; i<= s.length(); i++) {
                sb.append("4");
            }
            return sb.toString();
        }
        for(int i=s.length()-1; i>=0; i--) {
            Integer x = Integer.valueOf(i);

            if(x <=4) {
                sb.append(4);
            } else {
                sb.append(7);
            }
        }
        return sb.reverse().toString();
    }
}