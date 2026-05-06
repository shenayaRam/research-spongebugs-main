package com.sorald;
public class C204099{
  public static void main(String[] args) {
        String a="{\"id\":\"2\",\"name\":\"game2\"}";
        System.out.println("Before - "+a);
        System.out.println("After - "+a.replace("\"", "\\\""));
    }

}
