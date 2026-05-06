package com.sorald;
public class C333954{
public static void main(String[] args) throws Exception {
    char ch = 'a';
    String s = ch + "";
    for (int i=1; i<=10; i++){
        s += (char)(ch + i);
    }
    System.out.println(s);      
}

}
