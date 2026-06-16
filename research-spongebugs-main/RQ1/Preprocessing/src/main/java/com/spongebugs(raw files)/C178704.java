package com.sorald;
public class C178704{
private static String secondWay(String input) {
    String pattern = "^\\s+|\\s+$"; // notice it's a string
    return input.replaceAll(pattern, ""); 
}

}
