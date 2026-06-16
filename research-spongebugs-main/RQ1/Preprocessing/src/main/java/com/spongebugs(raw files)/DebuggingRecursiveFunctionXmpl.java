package com.sorald;
   import  java.util.Arrays;
/**
   <P>{@code java DebuggingRecursiveFunctionXmpl}</P>
 **/
public class DebuggingRecursiveFunctionXmpl  {
   public static final void main(String[] ignored)  {
      Integer[] aiToSearch = new Integer[]{2, 2, 3, 5, 6, 7, 7, 10, 112};
      search(aiToSearch, 5);
      search(aiToSearch, 6);
      search(aiToSearch, -23);
      search(aiToSearch, 23223);
   }
   private static Comparable search(Comparable[] a, Comparable key) {
      return  search(a, key, 0, a.length);
   }
   private static Comparable search(Comparable[] a, Comparable key, int left, int right) {
      System.out.println("Searching for " + key + " in " + Arrays.toString(a) + ", from " + left + "-" + right);
      while (left <= right) {
         int mid = left + (right - left) / 2;
         if (key.compareTo(a[mid]) < 0) {
            return search(a, key, left, mid - 1);
         } else if (key.compareTo(a[mid]) > 0) {
            return search(a, key, mid + 1, right);
         } else {
            System.out.println("Found at index " + mid);
            return a[mid];
         }
      }

        System.out.println("Not found. Returning -1");
        return -1;
    }
}

