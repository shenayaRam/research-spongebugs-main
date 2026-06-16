package com.sorald;
public class C174981{
public static boolean test(String a, String b) {
    if (a.length() > 4) {
        a = a.substring(a.length() - 4);
        if (b.length() > 4) {
            b = b.substring(b.length() - 4);
        }
    }
    return a.equals(b);
}

public static void main(String[] args) {
    System.out.println(test("aTest", "bTest"));
    System.out.println(test("aTest1", "bTest"));
}

}
