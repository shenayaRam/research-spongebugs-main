package com.sorald;
public class C71196{
public static void main(String[] args) {
    for (int i = 0; i < 10; i++) {
        spanishNumbers(6);
    }
}

public static void spanishNumbers(int num) {

    String[] numbers = {"uno", "dos", "tres", "cuatro", "cinco", "seis", "siete", "ocho", "nueve", "diez"};
    System.out.println(numbers[num -1]);
}

}
