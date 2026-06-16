package com.sorald;
public class C45936{
public static void generateGrayscale() {

    StringBuilder s = new StringBuilder();

    for (int i = 0; i < 256; i++) {
        String color = String.format("%02X%02X%02X", i, i, i);
        s.append(String.format("<tr><td style='background-color:%s'></td>", color));
    }

    System.out.println(s);
}

}
