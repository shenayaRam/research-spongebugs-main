package com.sorald;
public class Word implements Comparable<Word> {

  private int count;

  public int compareTo(Word w) {
    return w.count - this.count;
  }
}

