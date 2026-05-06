package com.sorald;
public class C191468{
public static void main(final String args[]) {
    final String sentence = "some sentence pattern1 and pattern10 or pattern20";
    System.out.println(sentence.replaceAll("pattern([\\d]*)", "(*pattern$1*)"));
}

}
