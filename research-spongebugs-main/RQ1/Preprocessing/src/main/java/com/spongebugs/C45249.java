package com.sorald;
public class C45249{
public static void main(String[] args) {
    String a = "i | subject, always in upper case of course";

    String b = "me | object";

    String c = "my | possessive adjective";

    System.out.println(a.substring(0, a.indexOf('|')));
    System.out.println(b.substring(0, b.indexOf('|')));
    System.out.println(c.substring(0, c.indexOf('|')));
}

}
