package com.sorald;
public class C83902{
public int[] getSubArray(int[] array, int index, int size) {
  int[] subArray = new int[size];
  int subArrayIndex = 0;
  for (int i = index; i < index + size; i++) {
    subArray[subArrayIndex] = array[i];
    subArrayIndex++;
  }
  return subArray;
}

}
