package com.sorald;
public class C198713{
public static int getMinValue(int... values) {
  // Handle null and the empty array
  if (values == null || values.length < 1) {
    return -1;
  }
  // start at the first element
  int minValue = values[0];
  for (int i = 1; i < values.length; i++) {
    if (values[i] < minValue) {
      minValue = values[i];
    }
  }
  // return the minimum value
  return minValue;
}

}
