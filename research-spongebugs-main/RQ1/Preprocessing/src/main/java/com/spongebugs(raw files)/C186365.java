package com.sorald;
public class C186365{
public static void main(String[] args) {
    String str = "name:jack,berk,john;teacher:smith,jan;course:math;";
    String[] values = str.split(";");

    for (String s : values) {
        if (s.contains("name:")) {
            System.out.println("name : " + s.replaceAll("name:", ""));
        } else if (s.contains("teacher:")) {
            System.out.println("teacher : " + s.replaceAll("teacher:", ""));
        } else if (s.contains("course:")) {
            System.out.println("course : " + s.replaceAll("course:", ""));
        }
    }
}

}
