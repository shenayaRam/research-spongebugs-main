package com.sorald;
public class C260830{
public static int countOccurance(String word, String sentence) {
    int count = 0;
    for (int i = 0; i + word.length() < sentence.length(); i++) {
        if (sentence.substring(i, i + word.length()).equalsIgnoreCase(
                word)) {
            count++;
        }
    }
    return count;
}

public static void main(String[] args) {
    System.out.println(countOccurance("Hello", "hello hello world"));
    System.out.println(countOccurance("Fi", "Fee Fi Fum"));
}

}
