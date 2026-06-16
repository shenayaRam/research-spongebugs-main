package com.sorald;
public class C278798{
static void degitir(){
  X = "Like so";
}
private static String X = "ahmet";

public static void main(String[] args) {
  System.out.println("X = " + X);
  degitir(); // <-- can modify the static X.
  System.out.println("X = " + X);
}

}
