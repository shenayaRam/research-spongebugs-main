package com.sorald;
public class C398362{
public String starOut(String str) {
    String pattern = "([^*]{0,1})\\*+([^*]{0,1})";
    return str.replaceAll(pattern, "");
}

}
