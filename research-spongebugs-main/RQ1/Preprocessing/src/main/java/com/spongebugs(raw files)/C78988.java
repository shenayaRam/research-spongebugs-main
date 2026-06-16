package com.sorald;
public class C78988{
public static void main(String[] args) {
    String str = "a'''''''b";
    str = str.replaceAll("[^']'('')*[^']", "###");
    System.out.println(str);
}

}
