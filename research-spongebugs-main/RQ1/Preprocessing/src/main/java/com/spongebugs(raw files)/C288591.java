package com.sorald;
class ObjectHolder<T> {
  private T obj;

  private ObjectHolder(T obj) {
    this.obj = obj;
  }

  public static ObjectHolder of(Object o) {
    return new ObjectHolder(o);
  }

  public T getValue() {
    return obj;
  }

  public void setValue(T value) {
    obj = value;

  }

  @Override
  public String toString() {
    return obj.toString();
  }
}

