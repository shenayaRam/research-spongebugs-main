package com.sorald;
public class C140071{
public static void main(String[] args) {
    StringBuilder stringBuilder = new StringBuilder();
    for(int i = 0; i < 4; i++) {
        System.out.println(stringBuilder.toString());
        stringBuilder.append("*");
    }
}

}
