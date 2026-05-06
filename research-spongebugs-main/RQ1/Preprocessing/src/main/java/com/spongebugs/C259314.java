package com.sorald;
public class C259314{
   public static <T extends Comparable<? super T>> T highest(T[] array) {
      if (array.length == 0)
         return null;
      T highest = array[0];
      for (int i = 1; i < array.length; i++) {
         if( array[i] == null ) continue;
         if( highest == null || !(highest.compareTo( array[i] ) > 0 ))
            highest = array[i];
      }
      return highest;
   }

}
