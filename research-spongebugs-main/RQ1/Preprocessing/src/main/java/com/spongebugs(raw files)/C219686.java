package com.sorald;
public class C219686{
public enum Yummy{
     CANDY ("yellow candy"), CAKE ("cookie");

     private String name;

     private Yummy(String name) {
         this.name = name;
     } 

     public String toString() {
         return this.name;
     }
}

}
