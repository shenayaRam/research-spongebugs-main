package com.sorald;
public class C315574{
public int bitRange(int value, int from, int to) {
  int waste = 31 - to;
  return (value << waste) >> (waste + from);
}

}
