package com.sorald;
public class C103812{
// <end issue>

private C103812() {}

public static String toString(Object[] array)
{
  StringBuilder builder = new StringBuilder();

for(Object o: array)
  {
    builder.append(o+"\t");
  }
  return builder.toString().trim();

}
}