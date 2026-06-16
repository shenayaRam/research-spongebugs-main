package com.sorald;
public class C267733{
public static void main(String[] args) {

    String str1 = "helloworld";
    String str2 = "hord";
    int pointer = 0;

    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < str1.length(); i++) {
        if (pointer < str2.length() && str1.charAt(i) == str2.charAt(pointer)) {
            sb.append(str1.charAt(i));
            pointer++;
        }
        else {
            sb.append('*');
        }
    }
    System.out.println(sb.toString());
}

}
