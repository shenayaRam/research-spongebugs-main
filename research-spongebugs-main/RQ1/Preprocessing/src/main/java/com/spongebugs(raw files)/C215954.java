package com.sorald;
public class C215954{
public int makeSmaller(int num) {
  int result = Math.abs(num) - 1;
  if(num > 0) return result;
  else return -result;
}

}
