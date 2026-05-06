package com.sorald;
public class C253108{
public static void main(String[] args) {
long start = System.currentTimeMillis();
int intSquare = 80;
int textLength = intSquare - 2;
String square = String.valueOf(textLength);
String textLine = "Tess is very beautiful. Tess is very beautiful. Tess is very beautiful. Tess is very beautiful. Tess is very beautiful. ";
String toPrint = null;
for (int i = 0; i < intSquare; i++) {
    System.out.print("*");
}
System.out.println();
for (int i = 0; i < textLength; i++) {
    toPrint = textLine.length() > textLength ? textLine.substring(0, textLength) : textLine;
    textLine = toPrint.length() == textLength ? textLine.substring(textLength) : "";
    System.out.printf("*%-" + square + "s*\n", toPrint);
}
for (int i = 0; i < intSquare; i++) {
    System.out.print("*");
}
long end = System.currentTimeMillis();
System.out.println();
System.out.println(end - start);
}

}
