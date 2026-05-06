package com.sorald;
public class C112048{
public static void main(String[] args) {
    char x = '0';
    for (int i = 0; i < 10; i++) {
        System.out.println(Character.getNumericValue(x++));
    }
}

}
