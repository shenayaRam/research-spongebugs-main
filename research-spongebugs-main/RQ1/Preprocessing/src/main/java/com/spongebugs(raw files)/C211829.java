package com.sorald;
public class C211829{
public static void main(String[] args) {
    String s1 = "1111.111.XYZ"; // can match with AAA, VVA, ASA etc.. if you want only ABC and XYZ, then Avinash's answer is the way to go..

    String s2 = "1111.111.ABC";

    System.out.println(s1.matches("\\d{4}\\.\\d{3}\\.[A-Z]{3}"));// [A-Z]{3} matches any capital letter exactly 3 times.
    System.out.println(s2.matches("\\d{4}\\.\\d{3}\\.[A-Z]{3}"));
}

}
