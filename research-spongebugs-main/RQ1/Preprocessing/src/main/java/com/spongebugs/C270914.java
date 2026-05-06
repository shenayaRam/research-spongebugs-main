package com.sorald;
public class C270914{
public static String replaceAllButFirst(String text, String toReplace, String replacement) {
    String[] parts = text.split(toReplace, 2);
    if(parts.length == 2) {  //Found at least one match
        return parts[0] + toReplace + parts[1].replaceAll(toReplace, replacement);
    } else { //no match found giving original text
        return text;
    }
}

public static void main(String[] args) {
    String x = "This is a sample test. This is a sample test. This is a sample test";
    System.out.println(replaceAllButFirst(x, "sample", "simple"));
}

}
