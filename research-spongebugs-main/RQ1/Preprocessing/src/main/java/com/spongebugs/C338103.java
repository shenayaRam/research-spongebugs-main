package com.sorald;
public class C338103{
boolean arrayEquality(int[] a, int[] b, int maxValue) {
  int[] aux = new int[maxValue];
  for (int i = 0; i < a.length; i++) {
    int value = a[i];
    aux[value]++;
  }
  for (int i = 0; i < b.length; i++) {
    int value = b[i];
    aux[value]--;
  }
  for (int i = 0; i < aux.length; i++) {
    if (aux[i] != 0) return false;
  }
  return true;
}

}
