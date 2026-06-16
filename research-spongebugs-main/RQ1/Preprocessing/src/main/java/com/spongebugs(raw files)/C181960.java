package com.sorald;
public class C181960{
    private static void printNum(int number) {
    String s = number + "";
    StringBuilder sb = new StringBuilder(s);
    s = sb.reverse().toString();
    sb = new StringBuilder();
    for (int i = s.length() - 1; i >= 0; i--) {
        sb.append(s.charAt(i));
        if (i % 2 == 1 && i != 1)
            sb.append(',');
    }
    System.out.println(sb);
}

}
