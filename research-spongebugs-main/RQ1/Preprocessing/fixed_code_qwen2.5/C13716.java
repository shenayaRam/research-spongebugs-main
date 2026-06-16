package com.sorald;

public class C13716 {
    private static String copyFrom(String[] in, String begin, String end) {
        StringBuilder sb = new StringBuilder();
        boolean start = false;
        for (String s : in) {
            if (!start) {
                start = s.equals(begin);
            } else {
                start = !s.equals(end);
                if (start) {
                    sb.append(s);
                }
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String[] name = {"aval", "H ---- ", "Singh", "Sawh", 
                 "Raman", " ---- ", "parminder", "kaur", 
// <end issue>
                 "jaspreet", "asneet", " ---- "};
        String keywords = copyFrom(name, "H ---- ", " ---- ");
        System.out.println(keywords);
    }
}