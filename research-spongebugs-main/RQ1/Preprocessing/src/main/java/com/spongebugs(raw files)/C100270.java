package com.sorald;
public class C100270{
public int search(int[] list, int[] searchList) {
  int listIndex = 0;
  int searchListIndex = 0;
  int foundIndex = -1;

  while (listIndex != list.length) {
    if (list[listIndex] == searchList[searchListIndex]) {
      if (searchListIndex == 0) {
        foundIndex = listIndex;
      }
      listIndex++;
      searchListIndex++;
    }
    else {
      listIndex++;
      searchListIndex = 0;
      foundIndex = -1;
    }
  }
  return foundIndex;
}

}
