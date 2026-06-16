package com.sorald;
public class C276520{
static boolean a = true;

public static void main(String[] args) {
    while (a == true) { // Or "while (a)", which is the same
        System.out.print(".");
        a = endLoop();
        // a will be false
        // and there will be no next iteration of the while loop,
        // because a is not true anymore
    }
}

public static boolean endLoop(/* We don't need arguments here */) {
    return false;
}

}
