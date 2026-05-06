package com.sorald;
public class C127452{
public static void main(String[] args) {
    String negative = "(123,456)";
    String positive = "123,456";

    System.out.println("negative: " + parse(negative));
    System.out.println("positive: " + parse(positive));
}

private static Integer parse(String parsed) {
    if (parsed.contains("(") || parsed.contains(")")) {
        parsed = parsed.replaceAll("[(),]", "");
        return Integer.valueOf(parsed) * -1;
    } else {
        parsed = parsed.replaceAll("[,]", "");
        return Integer.valueOf(parsed);
    }
}

}
