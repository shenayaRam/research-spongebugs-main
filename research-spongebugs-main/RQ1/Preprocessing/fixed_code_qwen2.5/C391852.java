package com.sorald;

class Chapter {
  private int num;

  private String text;
  public Chapter(int i, String s) { num = i; text = s; }
  public String getText() { return text; }
  public String toString() { return text; }

  // Fix the unused field by initializing it in the constructor
  public Chapter(int i) { num = i; text = ""; }
}