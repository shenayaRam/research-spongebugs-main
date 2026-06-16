package com.sorald;
public class C330979{
public static String printStrings(String a, int count) {
    String result = "";
    for (int i = 0 ; i < count ; i++)
    {
        result = result + a;
        if (i != (count-1))
            result = result + " ";
    }
    return result;
}
public static void main(String[] args) {
    System.out.println(printStrings("abc", 5));
}

}
