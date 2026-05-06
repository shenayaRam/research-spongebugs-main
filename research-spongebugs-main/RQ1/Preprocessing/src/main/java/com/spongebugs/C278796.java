package com.sorald;
public class C278796{
static void degitir(String s){
  //Only here can be written
}

public static void main(String[] args) {
  String X = "ahmet";
  System.out.println("X = " + X);
  degitir(X); // <-- cannot modify the X, it's local to main.
  System.out.println("X = " + X);
}

}
