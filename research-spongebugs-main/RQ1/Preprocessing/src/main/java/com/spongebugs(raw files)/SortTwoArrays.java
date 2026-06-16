package com.sorald;
   import  java.util.Arrays;
/**
   <P>{@code java SortTwoArrays}</P>
 **/
public class SortTwoArrays  {
   public static final void main(String[] ignored)  {
      test(new int[]{1, 2, 3, 10, 11, 12, 99, 100, 120, 10000},
           new int[]{35, 36, 37, 49, 51, 59, 1000, 2000, 2001, 9999});
   }
   private static final void test(int[] ints_a, int[] ints_b)  {
      System.out.println("A: " + Arrays.toString(ints_a));
      System.out.println("B: " + Arrays.toString(ints_b));
      System.out.println("Merged: " + Arrays.toString(mergeSortedLists(ints_a, ints_b)));
      System.out.println();
   }
   public static int[] mergeSortedLists(int[] arr1, int[] arr2)  {
      int[] sortedArr = new int[arr1.length + arr2.length];
      int n = 0, m = 0, independentCounter = 0;

      while (n < arr1.length || m < arr2.length)  {
         if (n != arr1.length && m != arr2.length)  {
            if (arr1[n] < arr2[m])  {
               sortedArr[independentCounter] = arr1[n++];
System.out.println("1. " + Arrays.toString(sortedArr));
            }  else  {
               sortedArr[independentCounter] = arr2[m++];
System.out.println("2. " + Arrays.toString(sortedArr));
            }
         }  else if (n == arr1.length)  {
            copy(m, independentCounter, arr2, sortedArr);
System.out.println("3. " + Arrays.toString(sortedArr));
            break;
         }  else if (m == arr2.length)  {
            copy(n, independentCounter, arr2, sortedArr);
System.out.println("4. " + Arrays.toString(sortedArr));
            break;
         }
         independentCounter++;
      }
      return sortedArr;
   }

   public static void copy(int copyFromUnsortedIndex, int copyToSortedIndex, int[] unsortedArr, int[] sortedArr)  {
      while (copyToSortedIndex < sortedArr.length && copyFromUnsortedIndex < unsortedArr.length)  {
         sortedArr[copyToSortedIndex++] = unsortedArr[copyFromUnsortedIndex++];
System.out.println("5. Copied  sortedArr[" + (copyToSortedIndex - 1) + "] (" + sortedArr[(copyToSortedIndex - 1)] + ") --> unsortedArr[" + (copyFromUnsortedIndex - 1) + "] (" + unsortedArr[(copyFromUnsortedIndex - 1)] + ")");
      }
   }
}

