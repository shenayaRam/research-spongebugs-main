package com.sorald;
public class C225838{
    // <end issue>

private C225838() {
        System.out.println("Constructor is not used"); // <start issue>
    }

public static  Double expm(Double A[][]) {
    return expm(A);
}

}