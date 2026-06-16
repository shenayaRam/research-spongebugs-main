package com.sorald;
public class C79819{
public int[] incrementArray(int[] array) {
  int[] incrementedArray = new int[array.length];
  for (int i = 0; i < array.length; i++) {
    incrementedArray[i] = array[i] + 1;
  }
  return incrementedArray;
}

}
