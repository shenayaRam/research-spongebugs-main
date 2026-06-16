package com.sorald;
   import  java.util.Arrays;
/**
   <P>{@code java CopyArraySubset}</P>
 **/
public class CopyArraySubset  {
   public static final void main(String[] ignored)  {
      int[] origInts = new int[] {0, 10, 20, 30, 40};
      int startIdx = 2;
      int newArrayLen = origInts.length - startIdx;
      int[] intsSubset = new int[newArrayLen];
      System.arraycopy(origInts, startIdx, intsSubset, 0, newArrayLen);

      System.out.println("origInts=" + Arrays.toString(origInts));
      System.out.println("intsSubset=" + Arrays.toString(intsSubset));
   }
}

