package com.sorald;
public class C283667{
 public static void main( String[] args ) {
        System.out.println(nGroup(0,2,new int[]{1,2,2,2,3,2}));   //0
        System.out.println(nGroup(1,2,new int[]{1,2,2,2,3,2}));   //4
        System.out.println(nGroup(2,2,new int[]{1,2,2,2,3,2}));   //2
        System.out.println(nGroup(3,2,new int[]{1,2,2,2,3,2}));   //1
        System.out.println(nGroup(4,2,new int[]{1,2,2,2,3,2}));   //0
        System.out.println(nGroup(2,2,new int[]{1,2,2,2,2,3,2})); //3
    }

    public static int nGroup(int nOccs, int val, int[] arr) {
        int count = 0;
        if (nOccs == 0 || arr == null)
            return count;

        for (int i=0; i<arr.length; i++) {
            int occs;
            for (occs = 0 ; i<arr.length && arr[i] == val ; i++, occs++);
            if (occs >= nOccs) count += occs - nOccs + 1;
        }
        return count;
    }

}
