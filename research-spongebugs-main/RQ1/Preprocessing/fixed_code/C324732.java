package com.sorald;
public class C324732 {
    public static void main(String[] args) {
        recurse(1);
    }

    public static void recurse(int n) {
        if (n == 5) return;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(" ");
        }
        if (n != 1) {
            System.out.println(sb.toString() + "This was written by call number " + n + ".");
        }

        recurse(n + 1);
        sb.setLength(0);
        for (int i = 0; i < n; i++) {
            sb.append(" ");
        }
        System.out.println(sb.toString() + "This ALSO was written by call number " + n + ".");
    }

}