package com.sorald;
public class C42423{
public static void main(String[] args){
  int number = new Integer(5); // you can comment this line when providing input from command line

  String word = new String("hello"); // you can comment this line when providing input from command line

    try {
      int method = Integer.parseInt(args[0]);
      word = args[1];

      if (number == 0){
        return "";
      }
      else{
        return word + method1(word,number-1);
      }
    } catch (NumberFormatException e) {
      System.out.println("Error: Argument must be a valid integer.");
    }
}

public static String method1(String word, int number) {
  if (number == 0){
     return "";
  }
  else{
     return word + method1(word,number-1);
  }
}