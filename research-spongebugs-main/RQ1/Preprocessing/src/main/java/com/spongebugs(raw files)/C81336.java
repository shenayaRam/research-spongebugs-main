package com.sorald;
public class C81336{
public static void main(String[] args) {
    char[] a = new char[] {1,2,3};
    char[] b = new char[] {1,2,3};
    char[] sum = new char[3];

    for(int i = 0; i < 3; i++)
        sum[i] = (char)((int)a[i] + (int)b[i]);
}

}
