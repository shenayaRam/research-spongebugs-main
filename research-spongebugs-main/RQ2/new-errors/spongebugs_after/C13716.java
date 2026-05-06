package com.sorald;
public class C13716{

    private static final String NEEDS_NAME = " ---- ";

private static String copyFrom(String[] in, String begin, String end) {
    StringBuilder sb = new StringBuilder();
    boolean start = false;
    if (in != null) {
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
    }
    return sb.toString();
}

public static void main(String[] args) {
     String[] name = {"aval", "H ---- ", "Singh", "Sawh", 
                 "Raman", NEEDS_NAME, "parminder", "kaur", 
                 "jaspreet", "asneet", NEEDS_NAME};
     String keywords = copyFrom(name, "H ---- ", NEEDS_NAME);
     System.out.println(keywords);
}

}
