package com.sorald;
public class C73421{
public int search(String[] array, String element)
{
  if(array == null || element == null)
    return -1;

  for(int i = 0; i < array.length; i++)
  {
    if(array[i].equals(element))
      return i;
  }
  return -1;
}

}
