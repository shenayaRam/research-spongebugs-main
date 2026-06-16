package com.sorald;
public class C162999{
public int foo(int i) { 
  if(i > 0) System.out.println("i: " + foo(i - 1));
  return i; 
}

}
