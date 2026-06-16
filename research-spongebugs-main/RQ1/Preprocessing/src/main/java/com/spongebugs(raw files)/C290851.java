package com.sorald;
public class C290851{
interface Foo<T extends Foo<T>> {
  T method();
}

}
