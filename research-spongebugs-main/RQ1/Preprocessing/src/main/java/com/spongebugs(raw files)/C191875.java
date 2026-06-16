package com.sorald;
public class C191875{
public boolean isEqual(Object left, Object right) {
  if (left == null) return right == null;
  else if (right == null) return false;
  return left.toString().equals(right.toString());
}

}
