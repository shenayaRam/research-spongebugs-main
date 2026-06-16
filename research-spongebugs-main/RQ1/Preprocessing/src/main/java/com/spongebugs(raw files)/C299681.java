package com.sorald;
public class C299681{
public static void test(String str) {
    String[] words = str.split("\\s+");
    for (String word : words) {
        System.out.println(word);
    }
}

}
