package com.sorald;
public class C34561{
public static void main(String[] args)
{
    int n = 10; // Number of iterations
    StringBuilder sb = new StringBuilder();

    for (int i = 0; i < n; i++) {
        if (i != n - 1) { // if it's not the last iteration
            sb.append("?,");
        } else {
            sb.append("?");
        }
    }
    System.out.println(sb.toString());
}

}
