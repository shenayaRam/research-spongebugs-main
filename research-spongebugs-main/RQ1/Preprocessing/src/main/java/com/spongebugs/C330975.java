package com.sorald;
public class C330975{
public static void main(String[] args) {
    System.out.println(printStrings("abc", 5));
}

public static String printStrings(String a, int numOfTimes) {
    StringBuilder sb = new StringBuilder(""); // StringBuilder is better than concatenating Strings
    for (int i = 1; i <= numOfTimes; i++) {
        // System.out.println(sb);
        sb.append(a);  // append String 
        sb.append(" "); // append space
    }
    sb.replace(sb.length()-1, sb.length(), ""); // replace last space 
    System.out.println(sb.length()); 
    return sb.toString(); // return String representation of StringBuilder sb
}

}
