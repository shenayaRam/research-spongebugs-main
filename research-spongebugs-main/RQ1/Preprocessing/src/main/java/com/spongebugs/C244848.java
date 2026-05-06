package com.sorald;
public class C244848{
public static void main(String[] args) {
        String yourString = "23412+\"11\"+244+\"11\"+abc+\"11\"";
        String result = "";
        String[] splitted = yourString.split("\"");
        if (splitted.length > 0) {
            for (int i = 1; i < splitted.length; i += 2) {
                result += splitted[i] + System.lineSeparator();
            }
            result = result.trim();
        }
        System.out.println(result);
    }

}
