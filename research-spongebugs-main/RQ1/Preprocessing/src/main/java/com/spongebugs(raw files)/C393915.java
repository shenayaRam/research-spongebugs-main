package com.sorald;
public class C393915{
public void main(String[] args) {

    String s1 = "RAMESH";
    String s2 = "SURESH";

    int i;
    int j;

    for (i = 0; i < s1.length(); i++) {
        System.out.print(s1.charAt(i));
        for (j = i; j <= i; j++) {
            if (j == i) {
                System.out.print(s2.charAt(j));
            }

        }

    }
}

}
