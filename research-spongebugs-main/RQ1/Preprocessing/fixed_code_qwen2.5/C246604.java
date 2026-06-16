package com.sorald;

public class C246604 {
  // <end issue>
  private static String getString() {
    try{
      return "a";
    } finally {
      return "b";
    }
  }

  // Remove or comment out the following line to fix the issue
  // public String getString() {
  //   return "a";
  // }

  // Add your own implementation of getString method here.
}