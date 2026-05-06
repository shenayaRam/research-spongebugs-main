package com.sorald;
public class C81855{
public static void main(String[] args) throws Exception {
    for (int value = 4; value <= 50; value += 4) {
        print(value++, "Even");
        print(value++, "Odd");
    }
}

private static void print(int value, String prefix) {
    System.out.println(prefix + " number");
    for (int diff = 4; diff >= 0; diff -= 2) System.out.println(value - diff);
}

}
