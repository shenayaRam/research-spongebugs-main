package com.sorald;
public class C307521{
public static void main(String[] args) {
        String name = "anna";
        int l = name.length();
        int d = l / 2;
        l = l - 1;
        char tmp;
        char tmp1;
        char[] arr = name.toCharArray();

        for (int j = 0; j < d; j++) /* to swap the characters */
        {
            tmp = arr[j];
            tmp1 = arr[l];
            arr[j] = tmp1;
            arr[l] = tmp;
            l = l - 1;
        }

        String str = String.valueOf(arr); /*
                                         * to convert the swapped char array
                                         * back to string
                                         */
        if (str.equals(name))
            System.out.println("True");
        else
            System.out.println("False");

    }

}
