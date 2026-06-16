package com.sorald;
public class C36021{
public static void main(String args[]) {
  String name = "B R ER";
  String temp = "";
  String[] a = {"U","G"};
  for (int i= 0 ; i < a.length ; i++) {
      temp = name.replaceFirst("\\s",a[i]);
      name = temp;
  }
  System.out.println(temp);
}

}
