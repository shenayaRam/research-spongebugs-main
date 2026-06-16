package com.sorald;
public class C324722{
public static void main(String[] args) {
    recurse(1, true, 1);
}

public static void recurse(int n, boolean loop, int add) {
    String temp = "";
    String out = "";

    for (int i = 0; i < n; i++) {
        temp += " ";
    }

    if (add > 0) {
        out = temp + "This was written by call number ";
    } else {
        out = temp + "This ALSO written by call number ";
    }

    if (n == 1 && !loop) {
        System.out.println(out + n + ".");
        return;
    } else if (n == 1) {
        recurse(n+add, false, add);
    } else if (n == 5) {
        add = add - 2 * add;
        recurse(n+add, false, add);
    } else {
        System.out.println(out + n + ".");
        recurse(n+add, false, add);
    }
}

}
