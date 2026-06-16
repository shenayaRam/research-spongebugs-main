package com.sorald;
import java.util.ArrayList;

class Compare {
  public static void main(String[] args) {
    ArrayList<String> a = new ArrayList<String>();
    a.add("Hello");
    a.add("Goodbye");
    ArrayList<String> b = new ArrayList<String>();
    b.add("Hello");
    b.add("Bye");

    if (a.size() != b.size()) {
      System.out.println("Arrays must have the same size");
      return;
    }

    ArrayList<Boolean> results = new ArrayList<Boolean>();
    for(int i = 0; i < a.size(); ++i)
      results.add(a.get(i).equals(b.get(i)));

    for(int i = 0; i < a.size(); ++i)
      System.out.println(results.get(i));
  }
}

