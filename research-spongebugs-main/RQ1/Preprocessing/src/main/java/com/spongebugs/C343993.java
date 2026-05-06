package com.sorald;
public class C343993{
public static int indexAnyOf(String of, String in) {
    for (int i = 0; i < in.length(); i++) {
        if (of.indexOf(in.charAt(i)) != -1) {
            return i;
        }
    }
    return -1;
}

public void test() {
    String agent = "JamesBond007.txt";
    int firstDigit = indexAnyOf("0123456789", agent);
    System.out.println(agent.substring(0, firstDigit) + "|" + agent.substring(firstDigit));
}

}
