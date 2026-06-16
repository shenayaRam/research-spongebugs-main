package com.sorald;


import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class OrderedSet {
  private final List<String> list = new ArrayList<>();
  private final Set<String> values = new HashSet<>();

  /**
   * Inserts a value if it is not a dup.
   * @return true if "value" was actually inserted (not a dup).
   */
  public boolean put(String value) {
    if (values.contains(value)) 
      return false;

    values.add(value);
    list.add(value);
    return true;
  }

  public boolean contains(String string) {
    return values.contains(string);
  }

  public Iterator<String> iterator() {
    return list.iterator();
  }

  public int size() { return list.size(); }

  public List<String> subList(int begin, int end) {
    return new MyList(begin, end);
  }

  private class MyList extends AbstractList<String> {
    private final int begin;
    private final int end;

    public MyList(int begin, int end) {
      this.begin = begin;
      this.end = end;
    }

    @Override public String get(int index) {
      return list.get(begin + index);
    }

    @Override public int size() { 
      return end - begin;
    }
  }
}

